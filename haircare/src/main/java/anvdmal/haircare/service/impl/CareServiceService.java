package anvdmal.haircare.service.impl;

import anvdmal.haircare.entity.CareService;
import anvdmal.haircare.repository.impl.CareServiceRepository;
import anvdmal.haircare.service.ICareServiceService;
import anvdmal.haircare.api.dto.CareServiceResponse;
import anvdmal.haircare.api.dto.PagedResponse;
import anvdmal.haircare.api.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

@Service
public class CareServiceService implements ICareServiceService {

    private CareServiceRepository careServiceRepository;

    @Override
    public CareServiceResponse getCareServiceById(UUID id) {
        CareService careService = careServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Care service", id));
        return toResponse(careService);
    }

    @Override
    public CareServiceResponse getCareServiceByName(String name) {
        CareService careService = careServiceRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Care service"));
        return toResponse(careService);
    }

    @Override
    public PagedResponse<CareServiceResponse> getAllCareServices(String category, int page, int size) {
        Stream<CareServiceResponse> services = careServiceRepository.findAll().stream()
                .sorted(Comparator.comparing(CareService::getId))
                .map(s -> new CareServiceResponse(s.getId(), s.getCategory().getName(), s.getName(), s.getBasePrice(), s.getBaseDuration()));

        if (category != null && !category.isBlank()) {
            services = services.filter(service -> service.getCategory().equalsIgnoreCase(category));
        }

        List<CareServiceResponse> allServices = services.toList();

        int totalElements = allServices.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, totalElements);

        List<CareServiceResponse> pageContent =
                (fromIndex > toIndex) ? List.of() : allServices.subList(fromIndex, toIndex);

        return new PagedResponse<>(pageContent, page, size, totalElements, totalPages, page >= totalPages - 1);
    }

    @Autowired
    public void setCareServiceRepository(CareServiceRepository careServiceRepository) {
        this.careServiceRepository = careServiceRepository;
    }

    private CareServiceResponse toResponse(CareService careService) {
        return new CareServiceResponse(careService.getId(), careService.getCategory().getName(),
                careService.getName(), careService.getBasePrice(), careService.getBaseDuration());
    }
}

