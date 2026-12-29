package anvdmal.haircare.controller;

import anvdmal.haircare.assembler.AppointmentModelAssembler;
import anvdmal.haircare.service.IAppointmentService;
import anvdmal.haircare.service.impl.AppointmentService;
import anvdmal.haircare.api.dto.AppointmentRequest;
import anvdmal.haircare.api.dto.AppointmentResponse;
import anvdmal.haircare.api.endpoints.AppointmentApi;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@RestController
public class AppointmentController implements AppointmentApi {

    private IAppointmentService appointmentService;
    private AppointmentModelAssembler modelAssembler;

    @Autowired
    public void setAppointmentService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @Autowired
    public void setModelAssembler(AppointmentModelAssembler modelAssembler) {
        this.modelAssembler = modelAssembler;
    }

    @Override
    public EntityModel<AppointmentResponse> getAppointmentById(UUID id) {
        return modelAssembler.toModel(appointmentService.getAppointmentById(id));
    }

    @Override
    public CollectionModel<EntityModel<AppointmentResponse>> getAllAppointments() {
        return modelAssembler.toCollectionModel(appointmentService.getAllAppointments());
    }

    @Override
    public EntityModel<AppointmentResponse> createAppointment(@Valid AppointmentRequest request) {
        return modelAssembler.toModel(appointmentService.createAppointment(request));
    }

    @Override
    public List<LocalTime> getAvailableSlots(UUID draftId, LocalDate date) {
        return appointmentService.getAvailableSlots(draftId, date);
    }

    @Override
    public CollectionModel<EntityModel<AppointmentResponse>> getAppointmentsByClientId(UUID clientId) {
        return modelAssembler.toCollectionModel(appointmentService.getAppointmentsByClientId(clientId));
    }

    @Override
    public EntityModel<AppointmentResponse> cancelAppointment(@PathVariable UUID id) {
        return modelAssembler.toModel(appointmentService.cancelAppointment(id));
    }
}