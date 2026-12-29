package anvdmal.haircare.controller;

import anvdmal.haircare.assembler.CalculateModelAssembler;
import anvdmal.haircare.service.ICalculateService;
import anvdmal.haircare.service.impl.CalculateService;
import anvdmal.haircare.api.dto.CalculateRequest;
import anvdmal.haircare.api.dto.CalculateResponse;
import anvdmal.haircare.api.endpoints.CalculateApi;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculateController implements CalculateApi {
    private ICalculateService calculateService;
    private CalculateModelAssembler modelAssembler;

    @Autowired
    public void setCalculateService(CalculateService calculateService) {
        this.calculateService = calculateService;
    }

    @Autowired
    public void setModelAssembler(CalculateModelAssembler modelAssembler) {
        this.modelAssembler = modelAssembler;
    }

    @Override
    public EntityModel<CalculateResponse> calculate(@Valid CalculateRequest request) {
        CalculateResponse response = calculateService.calculate(request);
        return modelAssembler.toModel(response);
    }
}
