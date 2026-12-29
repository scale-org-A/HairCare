package anvdmal.haircare.api.endpoints;

import anvdmal.haircare.api.dto.CareServiceResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@Tag(name = "care service", description = "API для управления услугами")
public interface CareServiceApi {
    @Operation(summary = "Получить список услуг с пагинацией")
    @ApiResponse(responseCode = "200", description = "Список услуг успешно получен")
    @GetMapping("/api/services")
    PagedModel<EntityModel<CareServiceResponse>> getAllCareServices(
            @Parameter(description = "Фильтр по категории услуг")
            @RequestParam(required = false) String category,

            @Parameter(description = "Номер страницы (0..N)")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Размер страницы")
            @RequestParam(defaultValue = "6") int size
    );

    @Operation(summary = "Получить одну услугу по id")
    @ApiResponse(responseCode = "200", description = "Услуга успешно получена")
    @GetMapping("/api/services/{id}")
    EntityModel<CareServiceResponse> getCareServiceById(@PathVariable UUID id);
}
