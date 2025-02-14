package domain;

import java.sql.Date;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
//@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "ticket_type")
/**
 * Ticket class
 */
public class Ticket {
    private Long ticketId;
    private String noPlace;
    private String code;
    private String status;
    private Date datePurchased;

    private Event event;
    private User user;

    /**
     * Default constructor
     */
    public Ticket() {
    }

    /**
     * @param noPlace
     * @param code
     * @param status
     * @param datePurchased
     * Define the ticket number, code, status and date purchased
     */
    public Ticket(String noPlace, String code, String status, Date datePurchased) {
        this.noPlace = noPlace;
        this.code = code;
        this.status = status;
        this.datePurchased = datePurchased;
    }

    @Id
    @GeneratedValue
    /**
     * @return
     * Return the ticket id
     */
    public Long getTicketId() {
        return ticketId;
    }

    /**
     * @param ticketId
     * Define the ticket id
     */
    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    /**
     * @return
     * Return the ticket number
     */
    public String getNoplace() {
        return noPlace;
    }

    /**
     * @param noplace
     * Define the ticket number
     */
    public void setNoplace(String noplace) {
        this.noPlace = noplace;
    }

    /**
     * @return
     * Return the ticket code
     */
    public String getCode() {
        return code;
    }

    /**
     * @param code
     * Define the ticket code
     */
    public void setCode(String code) {
        this.code = code;
    }
    
    @ManyToOne
    @JoinColumn(name = "event_id")
    /**
     * @return
     * Return the event
     */
    public Event getEvent() {
        return event;
    }

    /**
     * @param event
     * Define the event
     */
    public void setEvent(Event event) {
        this.event = event;
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    /**
     * @return
     * Return the user
     */
    public User getUser() {
        return user;
    }

    /**
     * @param user
     * Define the user
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * @return
     * Return the ticket status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status
     * Define the ticket status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return
     * Return the date purchased
     */
    public Date getDatePurchased() {
        return datePurchased;
    }

    /**
     * @param datePurchased
     * Define the date purchased
     */
    public void setDatePurchased(Date datePurchased) {
        this.datePurchased = datePurchased;
    }
}
