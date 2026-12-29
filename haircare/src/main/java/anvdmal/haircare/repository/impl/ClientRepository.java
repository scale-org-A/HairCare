package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.Client;
import anvdmal.haircare.repository.BaseRepository;
import anvdmal.haircare.repository.IClientRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class ClientRepository extends BaseRepository<Client, UUID> implements IClientRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public ClientRepository() {
        super(Client.class);
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        return entityManager.createQuery("select c from Client c where c.email = :email", Client.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    @Override
    public boolean existsByEmail(String email) {
        Long count = entityManager.createQuery("select count(c) from Client c where c.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }
}

