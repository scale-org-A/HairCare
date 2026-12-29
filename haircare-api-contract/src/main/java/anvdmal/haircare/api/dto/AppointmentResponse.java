package anvdmal.haircare.api.dto;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Relation(collectionRelation = "appointments", itemRelation = "appointment")
public class AppointmentResponse extends RepresentationModel<AppointmentResponse> {
    private final UUID id;
    private final UUID client;
    private final String service;
    private final Integer price;
    private final Integer duration;
    private final LocalDateTime startTime;
    private final boolean isActive;
    private final LocalDateTime createdTime;

    public AppointmentResponse(UUID id, UUID client, String service, Integer price, Integer duration, LocalDateTime startTime, boolean isActive, LocalDateTime createdTime) {
        this.id = id;
        this.client = client;
        this.service = service;
        this.price = price;
        this.duration = duration;
        this.startTime = startTime;
        this.isActive = isActive;
        this.createdTime = createdTime;
    }

    public UUID getId() {
        return id;
    }

    public UUID getClient() {
        return client;
    }

    public String getService() {
        return service;
    }

    public Integer getPrice() {
        return price;
    }

    public Integer getDuration() {
        return duration;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public boolean isActive() {
        return isActive;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AppointmentResponse that = (AppointmentResponse) o;
        return isActive == that.isActive && Objects.equals(id, that.id) && Objects.equals(client, that.client) && Objects.equals(service, that.service) && Objects.equals(price, that.price) && Objects.equals(duration, that.duration) && Objects.equals(startTime, that.startTime) && Objects.equals(createdTime, that.createdTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, client, service, price, duration, startTime, isActive, createdTime);
    }
}
