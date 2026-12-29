package anvdmal.haircare.api.dto;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.util.Objects;
import java.util.UUID;

@Relation(collectionRelation = "calculations", itemRelation = "calculation")
public class CalculateResponse extends RepresentationModel<CalculateResponse> {
    private final UUID draftId;
    private final UUID clientId;
    private final String service;
    private final Integer totalPrice;
    private final Integer totalDuration;

    public CalculateResponse(UUID draftId, UUID clientId, String service, Integer totalPrice, Integer totalDuration) {
        this.draftId = draftId;
        this.clientId = clientId;
        this.service = service;
        this.totalPrice = totalPrice;
        this.totalDuration = totalDuration;
    }

    public UUID getDraftId() {
        return draftId;
    }

    public UUID getClientId() {
        return clientId;
    }

    public String getService() {
        return service;
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public Integer getTotalDuration() {
        return totalDuration;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CalculateResponse that = (CalculateResponse) o;
        return Objects.equals(draftId, that.draftId) && Objects.equals(clientId, that.clientId) && Objects.equals(service, that.service) && Objects.equals(totalPrice, that.totalPrice) && Objects.equals(totalDuration, that.totalDuration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), draftId, clientId, service, totalPrice, totalDuration);
    }
}
