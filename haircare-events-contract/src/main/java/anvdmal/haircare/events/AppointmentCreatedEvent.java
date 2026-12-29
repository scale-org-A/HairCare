package anvdmal.haircare.events;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public record AppointmentCreatedEvent(
        UUID appointmentId,
        UUID draftId,
        String serviceName,
        int price,
        int duration,
        LocalDateTime startTime,
        Boolean isActive,
        LocalDateTime createdTime
) implements Serializable {}