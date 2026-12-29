package anvdmal.haircare.api.endpoints;

import anvdmal.haircare.api.dto.AppointmentResponse;
import anvdmal.haircare.api.dto.AppointmentRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Tag(name = "appointment", description = "API для записи на услуги по уходу за волосами")
public interface AppointmentApi {

    @Operation(summary = "Получить запись по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Запись успешно получена"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена")
    })
    @GetMapping("/api/appointments/{id}")
    EntityModel<AppointmentResponse> getAppointmentById(@PathVariable("id") UUID id);

    @Operation(summary = "Получить все записи")
    @ApiResponse(responseCode = "200", description = "Список всех записей успешно получен")
    @GetMapping("/api/appointments")
    CollectionModel<EntityModel<AppointmentResponse>> getAllAppointments();

    @Operation(summary = "Создать и подтвердить запись")
    @ApiResponse(responseCode = "201", description = "Запись успешно создана и подтверждена")
    @PostMapping(value = "/api/appointments", consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    EntityModel<AppointmentResponse> createAppointment(@Valid @RequestBody AppointmentRequest request);

    @Operation(summary = "Получить доступные временные слоты для записи",
            description = "Использует draftId, чтобы учитывать длительность услуги клиента. " +
                          "Возвращает список слотов, свободных для выбранной даты."
    )
    @ApiResponse(responseCode = "200", description = "Список доступных слотов успешно получен")
    @GetMapping("/api/appointments/available-slots")
    List<LocalTime> getAvailableSlots(
            @RequestParam("draftId") UUID draftId,
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    );

    @Operation(summary = "Получение списка записей по ID клиента")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список успешно получен"),
            @ApiResponse(responseCode = "404", description = "Клиент не найден")
    })
    @GetMapping("/api/appointments/client/{clientId}")
    CollectionModel<EntityModel<AppointmentResponse>> getAppointmentsByClientId(@PathVariable UUID clientId);

    @Operation(summary = "Отменить запись по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Запись успешно отменена"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена")
    })
    @PutMapping(value = "/api/appointments/{id}/cancel")
    EntityModel<AppointmentResponse> cancelAppointment(@PathVariable("id") UUID id);
}