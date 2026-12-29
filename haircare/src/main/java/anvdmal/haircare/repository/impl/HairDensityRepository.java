package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.HairDensity;
import anvdmal.haircare.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class HairDensityRepository extends BaseRepository<HairDensity, UUID> {
    public HairDensityRepository() {
        super(HairDensity.class);
    }
}
