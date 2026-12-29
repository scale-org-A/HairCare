package anvdmal.haircare.api.endpoints;

import anvdmal.haircare.api.dto.LoginResponse;
import anvdmal.haircare.api.dto.RegisterRequest;
import anvdmal.haircare.api.dto.LoginRequest;
import anvdmal.haircare.api.dto.RegisterResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "client", description = "API для управления клиентами")
public interface ClientApi {

    @Operation(summary = "Регистрация нового клиента")
    @ApiResponse(responseCode = "201", description = "Клиент успешно зарегистрирован")
    @PostMapping(value = "/api/clients/register", consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    RegisterResponse register(@Valid @RequestBody RegisterRequest request);

    @Operation(summary = "Аутентификация клиента")
    @ApiResponse(responseCode = "200", description = "Вход успешно выполнен")
    @PostMapping(value = "/api/clients/login", consumes = "application/json")
    LoginResponse login(@Valid @RequestBody LoginRequest request);

    @Operation(summary = "Выход клиента")
    @ApiResponse(responseCode = "200", description = "Выход выполнен")
    @PostMapping("/logout")
    void logout(@RequestHeader("Email") String email);
}

