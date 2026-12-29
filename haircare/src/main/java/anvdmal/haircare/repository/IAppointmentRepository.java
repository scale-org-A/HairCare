package anvdmal.haircare.repository;

import anvdmal.haircare.entity.Appointment;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface IAppointmentRepository {
    List<Appointment> findByClientId(UUID clientId);

    List<Appointment> findByDate(LocalDate date);
}