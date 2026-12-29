package anvdmal.haircare.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank(message = "Введите имя")
        String name,

        @NotBlank(message = "Введите email")
        @Email(message = "Некорректный email")
        String email,

        @NotBlank(message = "Введите пароль")
        String password
) {}
