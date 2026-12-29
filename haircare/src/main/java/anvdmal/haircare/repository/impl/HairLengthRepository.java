package anvdmal.haircare.repository.impl;

import anvdmal.haircare.entity.HairLength;
import anvdmal.haircare.repository.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class HairLengthRepository extends BaseRepository<HairLength, UUID> {
    public HairLengthRepository() {
        super(HairLength.class);
    }
}
