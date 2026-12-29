package anvdmal.haircare.service;

import anvdmal.haircare.api.dto.CalculateRequest;
import anvdmal.haircare.api.dto.CalculateResponse;

public interface ICalculateService {
    CalculateResponse calculate(CalculateRequest requestDto);
}

