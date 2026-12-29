package anvdmal.haircare.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
@Entity
@Table(name = "hair_length")
public class HairLength extends BaseEntity {
    private String name;
    public HairLength(String name) {
        this.name = name;
    }

    protected HairLength() {}

    @Column(name = "name", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

