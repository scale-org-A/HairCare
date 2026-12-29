package anvdmal.haircare.service;

import anvdmal.haircare.service.casheModel.Draft;

import java.util.Optional;
import java.util.UUID;

public interface IDraftService {
    void put(UUID draftId, Draft draft);
    Optional<Draft> get(UUID draftId);
    void remove(UUID draftId);
}

