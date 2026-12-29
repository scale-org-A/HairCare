package anvdmal.haircare.repository;

import anvdmal.haircare.entity.Client;

import java.util.Optional;

public interface IClientRepository {
    Optional<Client> findByEmail(String email);

    boolean existsByEmail(String email);
}
