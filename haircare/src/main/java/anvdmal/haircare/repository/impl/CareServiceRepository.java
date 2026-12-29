package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.CareService;
import anvdmal.haircare.entity.ServiceCategory;
import anvdmal.haircare.repository.BaseRepository;
import anvdmal.haircare.repository.ICareServiceRepository;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CareServiceRepository extends BaseRepository<CareService, UUID> implements ICareServiceRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public CareServiceRepository() {
        super(CareService.class);
    }

    @Override
    public List<CareService> findByCategory(ServiceCategory category, int page, int size) {
        return entityManager.createQuery("select s from CareService s where s.category = :category", CareService.class)
                .setParameter("category", category)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }
}

