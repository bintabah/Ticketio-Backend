package domain;

import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
/**
 * User class
 */
public class User {
    private Long userId;
    private String name;
    private String firstName;
    private String email;
    private String password;
    private String contact;
    private String role;
    
    @JsonIgnore
    private List<Ticket> tickets;

    /**
     * Default constructor
     */
    public User() {
        this.tickets = new ArrayList<>();
    }

    /**
     * @param name
     * @param firstName
     * @param email
     * @param password
     * @param contact
     * @param role
     * Define the user name, first name, email, password, contact and role
     */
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
    /**
     * @return
     * Return the user id
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * @param userId
     * Define the user id
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * @return
     * Return the user name
     */
    public String getName() {
        return name;
    }

    /**
     * @param userName
     * Define the user name
     */
    public void setName(String userName) {
        this.name = userName;
    }

    /**
     * @return
     * Return the user first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * @param userFirstName
     * Define the user first name
     */
    public void setFirstName(String userFirstName) {
        this.firstName = userFirstName;
    }

    /**
     * @return
     * Return the user email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param userEmail
     * Define the user email
     */
    public void setEmail(String userEmail) {
        this.email = userEmail;
    }

    /**
     * @return
     * Return the user password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param userPassword
     * Define the user password
     */
    public void setPassword(String userPassword) {
        this.password = userPassword;
    }

    /**
     * @return
     * Return the user contact
     */
    public String getContact() {
        return contact;
    }

    /**
     * @param userContact
     * Define the user contact
     */
    public void setContact(String userContact) {
        this.contact = userContact;
    }

    /**
     * @return
     * Return the user role
     */
    public String getRole() {
        return role;
    }

    /**
     * @param userRole
     * Define the user role
     */
    public void setRole(String userRole) {
        this.role = userRole;
    }

    
    @OneToMany(mappedBy = "user", cascade = CascadeType.PERSIST)
    /**
     * @return
     * Return the user tickets
     */
    public List<Ticket> getTickets() {
        return tickets;
    }

    /**
     * @param userTickets
     * Define the user tickets
     */
    public void setTickets(List<Ticket> userTickets) {
        this.tickets = userTickets;
    }

    /**
     * @param ticket
     * Add a ticket to the user
     */
    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
    }

    /**
     * @param email
     * @param password
     * Login the user with the email and password
     */
    public void login(String email, String password) {
     // TODO
    }
}
