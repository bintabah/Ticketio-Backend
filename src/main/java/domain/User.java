package domain;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class User {
    private Long userId;
    private String name;
    private String firstName;
    private String email;
    private String password;
    private String contact;
    private String role;

    private List<Ticket> tickets;

    public User() {
    }

    public User(String name, String firstName, String email, String password, String contact, String role) {
        this.name = name;
        this.firstName = firstName;
        this.email = email;
        this.password = password;
        this.contact = contact;
        this.role = role;
    }

    @Id
    @GeneratedValue
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String userName) {
        this.name = userName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String userFirstName) {
        this.firstName = userFirstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String userEmail) {
        this.email = userEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String userPassword) {
        this.password = userPassword;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String userContact) {
        this.contact = userContact;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String userRole) {
        this.role = userRole;
    }

    @OneToMany(mappedBy = "user", cascade = CascadeType.PERSIST)
    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> userTickets) {
        this.tickets = userTickets;
    }

    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
    }

    public void login(String email, String password) {
     // TODO
    }
}
