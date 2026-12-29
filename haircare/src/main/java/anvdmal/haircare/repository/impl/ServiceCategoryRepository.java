package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.ServiceCategory;
import anvdmal.haircare.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class ServiceCategoryRepository extends BaseRepository<ServiceCategory, UUID> {
    public ServiceCategoryRepository() {
        super(ServiceCategory.class);
    }
}
