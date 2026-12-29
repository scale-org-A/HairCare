package anvdmal.haircare.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "clients")
public class Client extends BaseEntity {
    private String email;
    private String password;
    private String name;
    private List<Appointment> appointments;

    public Client(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    protected Client() {}

    @Column(name = "email", nullable = false, unique = true)
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Column(name = "password", nullable = false)
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Column(name = "name", nullable = false)
    public String getName() { return name; }
    public void setName(String fullName) { this.name = fullName; }

    @OneToMany(mappedBy = "client", targetEntity = Appointment.class)
    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }
}

