package anvdmal.haircare.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "hair_density")
public class HairDensity extends BaseEntity {
    private String name;

    public HairDensity(String name) {
        this.name = name;
    }

    protected HairDensity() {
    }

    @Column(name = "name", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

