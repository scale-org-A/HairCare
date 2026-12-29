package anvdmal.haircare.api.dto;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.util.Objects;
import java.util.UUID;
@Relation(collectionRelation = "care-services", itemRelation = "care-service")
public class CareServiceResponse extends RepresentationModel<CareServiceResponse> {
    private final UUID id;
    private final String category;
    private final String name;
    private final Integer basePrice;
    private final Integer baseDuration;

    public CareServiceResponse(UUID id, String category, String name, Integer basePrice, Integer baseDuration) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.basePrice = basePrice;
        this.baseDuration = baseDuration;
    }

    public UUID getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public Integer getBasePrice() {
        return basePrice;
    }

    public Integer getBaseDuration() {
        return baseDuration;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CareServiceResponse that = (CareServiceResponse) o;
        return Objects.equals(id, that.id) && Objects.equals(category, that.category) && Objects.equals(name, that.name) && Objects.equals(basePrice, that.basePrice) && Objects.equals(baseDuration, that.baseDuration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, category, name, basePrice, baseDuration);
    }
}
