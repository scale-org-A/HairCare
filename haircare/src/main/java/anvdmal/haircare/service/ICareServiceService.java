package anvdmal.haircare.service;

import anvdmal.haircare.api.dto.CareServiceResponse;
import anvdmal.haircare.api.dto.PagedResponse;

import java.util.UUID;

public interface ICareServiceService {
    CareServiceResponse getCareServiceById(UUID id);
    CareServiceResponse getCareServiceByName(String name);
    PagedResponse<CareServiceResponse> getAllCareServices(String category, int page, int size);
}
