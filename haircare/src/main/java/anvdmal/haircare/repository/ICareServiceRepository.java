package anvdmal.haircare.repository;

import anvdmal.haircare.entity.CareService;
import anvdmal.haircare.entity.ServiceCategory;

import java.util.List;

public interface ICareServiceRepository {
    List<CareService> findByCategory(ServiceCategory category, int page, int size);
}
