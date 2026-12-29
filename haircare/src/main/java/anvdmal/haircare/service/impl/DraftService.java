package anvdmal.haircare.service.impl;

import anvdmal.haircare.service.IDraftService;
import anvdmal.haircare.service.casheModel.Draft;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;


@Service
public class DraftService implements IDraftService {

    private final Map<UUID, Draft> cache = new HashMap<>();

    @Override
    public void put(UUID draftId, Draft draft) {
        cache.put(draftId, draft);
    }
    @Override
    public Optional<Draft> get(UUID draftId) {
        return Optional.ofNullable(cache.get(draftId));
    }
    @Override
    public void remove(UUID draftId) {
        cache.remove(draftId);
    }
}