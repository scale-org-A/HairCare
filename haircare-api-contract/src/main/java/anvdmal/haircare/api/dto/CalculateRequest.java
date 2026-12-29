package anvdmal.haircare.api.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CalculateRequest(
        @NotNull UUID clientId,
        @NotNull(message = "Выберите услугу")
        String service,

        @NotNull(message = "Введите информацию о типе волос")
        String hairType,

        @NotNull(message = "Введите информацию о длине волос")
        String hairLength,

        @NotNull(message = "Введите информацию о густоте волос")
        String hairDensity
) {}