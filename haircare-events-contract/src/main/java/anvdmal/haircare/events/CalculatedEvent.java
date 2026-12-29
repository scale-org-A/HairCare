package anvdmal.haircare.events;

import java.io.Serializable;
import java.util.UUID;

public record CalculatedEvent(
        UUID draftId,
        String serviceName,
        String hairType,
        String hairLength,
        String hairDensity,
        int totalPrice,
        int totalDuration
) implements Serializable {}
