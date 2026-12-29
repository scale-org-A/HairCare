package anvdmal.haircare.service.casheModel;

import java.util.UUID;

public class Draft {
    private UUID draftId;
    private UUID clientId;
    private UUID serviceId;
    private Integer price;
    private Integer duration;

    public Draft(UUID clientId, UUID serviceId, Integer price, Integer duration) {
        this.draftId = UUID.randomUUID() ;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.price = price;
        this.duration = duration;
    }

    public UUID getDraftId() {
        return draftId;
    }

    public void setDraftId(UUID draftId) {
        this.draftId = draftId;
    }

    public UUID getClientId() {
        return clientId;
    }

    public void setClientId(UUID clientId) {
        this.clientId = clientId;
    }

    public UUID getServiceId() {
        return serviceId;
    }

    public void setServiceId(UUID serviceId) {
        this.serviceId = serviceId;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}