package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.HairType;
import anvdmal.haircare.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class HairTypeRepository extends BaseRepository<HairType, UUID> {
    public HairTypeRepository() {
        super(HairType.class);
    }
}
