package anvdmal.haircare.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "services")
public class CareService extends BaseEntity {
    private String name;
    private ServiceCategory category;
    private Integer basePrice;
    private Integer baseDuration;
    private List<Appointment> appointments;

    public CareService(String name, Integer basePrice, Integer baseDuration) {
        this.name = name;
        this.basePrice = basePrice;
        this.baseDuration = baseDuration;
    }

    protected CareService() {}

    @Column(name = "name", nullable = false, length = 127)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id", nullable = false)
    public ServiceCategory getCategory() {
        return category;
    }

    public void setCategory(ServiceCategory category) {
        this.category = category;
    }

    @Column(name = "base_price", nullable = false)
    public Integer getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Integer basePrice) {
        this.basePrice = basePrice;
    }

    @Column(name = "base_duration", nullable = false)
    public Integer getBaseDuration() {
        return baseDuration;
    }

    public void setBaseDuration(Integer baseDuration) {
        this.baseDuration = baseDuration;
    }

    @OneToMany(mappedBy = "careService", targetEntity = Appointment.class)
    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }
}