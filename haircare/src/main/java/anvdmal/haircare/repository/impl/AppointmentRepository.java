package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.Appointment;
import anvdmal.haircare.repository.BaseRepository;
import anvdmal.haircare.repository.IAppointmentRepository;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public class AppointmentRepository extends BaseRepository<Appointment, UUID> implements IAppointmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public AppointmentRepository() {
        super(Appointment.class);
    }

    @Override
    public List<Appointment> findByClientId(UUID clientId) {
        return entityManager.createQuery("select a from Appointment a where a.client.id = :clientId", Appointment.class)
                .setParameter("clientId", clientId)
                .getResultList();
    }

    @Override
    public List<Appointment> findByDate(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        return entityManager.createQuery("select a from Appointment a where a.startTime >= :start and a.startTime < :end and a.active = true", Appointment.class)
                .setParameter("start", start)
                .setParameter("end", end)
                .getResultList();
    }
}