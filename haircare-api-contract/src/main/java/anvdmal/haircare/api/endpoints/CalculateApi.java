package anvdmal.haircare.api.endpoints;

import anvdmal.haircare.api.dto.CalculateRequest;
import anvdmal.haircare.api.dto.CalculateResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

@Tag(name = "price", description = "API для расчёта стоимости и длительности услуг по уходу за волосами")
public interface CalculateApi {

    @Operation(summary = "Рассчитать предварительную стоимость и длительность услуги")
    @ApiResponse(responseCode = "200", description = "Рассчет успешно выполнен")
    @PostMapping(value = "/api/calculate", consumes = "application/json")
    EntityModel<CalculateResponse> calculate(@Valid @RequestBody CalculateRequest request);
}
