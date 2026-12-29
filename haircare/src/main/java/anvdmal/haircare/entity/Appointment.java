package anvdmal.haircare.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment extends BaseEntity {
    private Client client;
    private CareService careService;
    private Integer price;
    private Integer duration;
    private LocalDateTime startTime;
    private boolean isActive;
    private LocalDateTime createdTime;

    public Appointment(Client client, CareService careService, Integer price, Integer duration, LocalDateTime startTime) {
        this.client = client;
        this.careService = careService;
        this.price = price;
        this.duration = duration;
        this.startTime = startTime;
        this.isActive = true;
        this.createdTime = LocalDateTime.now();
    }

    protected Appointment() {}

    @ManyToOne
    @JoinColumn(name = "client_id", referencedColumnName = "id", nullable = false)
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @ManyToOne
    @JoinColumn(name = "service_id", referencedColumnName = "id", nullable = false)
    public CareService getCareService() {
        return careService;
    }

    public void setCareService(CareService service) {
        this.careService = service;
    }

    @Column(name = "price", nullable = false)
    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    @Column(name = "duration", nullable = false)
    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    @Column(name = "start_time", nullable = false)
    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    @Column(name = "is_active", nullable = false)
    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Column(name = "created_time", nullable = false)
    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }
}