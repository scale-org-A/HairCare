package anvdmal.haircare.api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record AppointmentRequest(
        @NotNull UUID draftId,
        @NotNull(message = "Выберите дату и время для записи")
        LocalDateTime startTime
) {}
