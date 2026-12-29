package anvdmal.haircare.events;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public record AppointmentCancelledEvent(
        UUID appointmentId,
        String serviceName,
        LocalDateTime startTime,
        Boolean isActive,
        LocalDateTime cancelTime
) implements Serializable {}