package anvdmal.haircare.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "hair_type")
public class HairType extends BaseEntity {
    private String name;

    public HairType(String name) {
        this.name = name;
    }

    protected HairType() {}

    @Column(name = "name", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}