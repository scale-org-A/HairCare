package anvdmal.haircare.service.impl;

import anvdmal.haircare.config.RabbitMQConfig;
import anvdmal.haircare.entity.Appointment;
import anvdmal.haircare.entity.CareService;
import anvdmal.haircare.entity.Client;
import anvdmal.haircare.repository.impl.AppointmentRepository;
import anvdmal.haircare.repository.impl.CareServiceRepository;
import anvdmal.haircare.repository.impl.ClientRepository;
import anvdmal.haircare.service.IAppointmentService;
import anvdmal.haircare.service.casheModel.Draft;
import anvdmal.haircare.api.dto.AppointmentRequest;
import anvdmal.haircare.api.dto.AppointmentResponse;
import anvdmal.haircare.api.exception.BadRequestException;
import anvdmal.haircare.api.exception.ResourceNotFoundException;
import anvdmal.haircare.events.AppointmentCancelledEvent;
import anvdmal.haircare.events.AppointmentCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AppointmentService implements IAppointmentService {
    private AppointmentRepository appointmentRepository;
    private ClientRepository clientRepository;
    private CareServiceRepository careServiceRepository;
    private DraftService draftService;
    private RabbitTemplate rabbitTemplate;

    @Override
    public AppointmentResponse getAppointmentById(UUID id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", id));

        return toResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream().map(this::toResponse)
                .toList();
    }

    @Override
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        Draft draft = draftService.get(request.draftId())
                .orElseThrow(() -> new ResourceNotFoundException("Draft", request.draftId()));

        Client client = clientRepository.findById(draft.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client", draft.getClientId()));

        CareService service = careServiceRepository.findById(draft.getServiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Care service", draft.getServiceId()));

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime minAppointmentTime = now.plusMinutes(30);
        
        if (request.startTime().isBefore(minAppointmentTime)) {
            throw new BadRequestException("Нельзя создать запись на время, которое уже прошло или начинается менее чем через 30 минут. Минимальное доступное время: " + minAppointmentTime);
        }

        Appointment newAppointment = toEntity(request, client, service, draft.getPrice(), draft.getDuration());

        appointmentRepository.create(newAppointment);
        draftService.remove(request.draftId());

        AppointmentCreatedEvent event = new AppointmentCreatedEvent(newAppointment.getId(), request.draftId(), service.getName(), newAppointment.getPrice(),
                newAppointment.getDuration(), newAppointment.getStartTime(), newAppointment.isActive(), newAppointment.getCreatedTime());
        rabbitTemplate.convertAndSend(RabbitMQConfig.TOPIC_EXCHANGE, RabbitMQConfig.ROUTING_KEY_APPOINTMENT_CREATED, event);

        return toResponse(newAppointment);
    }

    @Override
    public List<AppointmentResponse> getAppointmentsByClientId(UUID clientId) {
        return appointmentRepository.findByClientId(clientId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<LocalTime> getAvailableSlots(UUID draftId, LocalDate date) {
        Draft draft = draftService.get(draftId)
                .orElseThrow(() -> new ResourceNotFoundException("Draft", draftId));

        List<Appointment> appointments = appointmentRepository.findByDate(date);
        int duration = draft.getDuration();

        return generateAvailableSlots(date, appointments, duration);
    }

    private List<LocalTime> generateAvailableSlots(LocalDate date, List<Appointment> appointments, int durationMinutes) {
        List<LocalTime> result = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        
        LocalDateTime minAppointmentTime = now.plusMinutes(30);

        LocalTime startOfDay = LocalTime.of(10, 0);
        LocalTime endOfDay = LocalTime.of(19, 0);

        int stepMinutes = 30;

        for (LocalTime time = startOfDay; !time.plusMinutes(durationMinutes).isAfter(endOfDay); time = time.plusMinutes(stepMinutes)) {
            LocalDateTime slotStart = LocalDateTime.of(date, time);

            if (slotStart.isBefore(minAppointmentTime)) continue;

            if (isSlotAvailable(slotStart, durationMinutes, appointments)) {
                result.add(time);
            }
        }

        return result;
    }


    private boolean isSlotAvailable(LocalDateTime slotStart, int durationMinutes, List<Appointment> appointments) {
        LocalDateTime slotEnd = slotStart.plusMinutes(durationMinutes);

        return appointments.stream().noneMatch(a -> {
            LocalDateTime appointmentEnd = a.getStartTime().plusMinutes(a.getDuration());
            return !slotStart.isAfter(appointmentEnd) && !a.getStartTime().isAfter(slotEnd);
        });
    }

    @Override
    public AppointmentResponse cancelAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", appointmentId));

        appointment.setActive(false);
        appointmentRepository.update(appointment);

        AppointmentCancelledEvent event = new AppointmentCancelledEvent(appointment.getId(), appointment.getCareService().getName(),
                appointment.getStartTime(), appointment.isActive(), LocalDateTime.now());
        rabbitTemplate.convertAndSend(RabbitMQConfig.TOPIC_EXCHANGE, RabbitMQConfig.ROUTING_KEY_APPOINTMENT_CANCELLED, event);

        return toResponse(appointment);
    }

    @Autowired
    public void setAppointmentRepository(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Autowired
    public void setClientRepository(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Autowired
    public void setCareServiceRepository(CareServiceRepository careServiceRepository) {
        this.careServiceRepository = careServiceRepository;
    }

    @Autowired
    public void setDraftService(DraftService draftService) {
        this.draftService = draftService;
    }

    @Autowired
    public void setRabbitTemplate(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private Appointment toEntity(AppointmentRequest request, Client client, CareService careService, Integer price, Integer duration) {
        return new Appointment(client, careService, price, duration, request.startTime());
    }

    private AppointmentResponse toResponse(Appointment appointment) {
        return new AppointmentResponse(appointment.getId(), appointment.getClient().getId(), appointment.getCareService().getName(),
                appointment.getPrice(), appointment.getDuration(), appointment.getStartTime(), appointment.isActive(), appointment.getCreatedTime());
    }
}