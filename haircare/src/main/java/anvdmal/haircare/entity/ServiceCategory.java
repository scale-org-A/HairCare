package anvdmal.haircare.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "service_categories")
public class ServiceCategory extends BaseEntity {
    private String name;
    List<CareService> services;

    public ServiceCategory(String name) {
        this.name = name;
    }

    protected ServiceCategory() {
    }

    @Column(name = "name", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @OneToMany(mappedBy = "category", targetEntity = CareService.class)
    public List<CareService> getServices() {
        return services;
    }

    public void setServices(List<CareService> services) {
        this.services = services;
    }
}