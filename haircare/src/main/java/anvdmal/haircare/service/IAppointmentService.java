package anvdmal.haircare.service;

import anvdmal.haircare.api.dto.AppointmentRequest;
import anvdmal.haircare.api.dto.AppointmentResponse;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public interface IAppointmentService {
    AppointmentResponse getAppointmentById(UUID id);
    List<AppointmentResponse> getAllAppointments();
    AppointmentResponse createAppointment(AppointmentRequest requestDto);
    List<AppointmentResponse> getAppointmentsByClientId(UUID clientId);
    List<LocalTime> getAvailableSlots(UUID draftId, LocalDate date);
    AppointmentResponse cancelAppointment(UUID appointmentId);
}