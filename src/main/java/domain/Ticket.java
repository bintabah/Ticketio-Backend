package domain;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Ticket {
    private Long ticketId;
    private String noPlace;
    private String code;
    private String status;
    private Date datePurschased;


    private Event event;
    private User user;

    public Ticket() {
    }

    public Ticket(String noPlace, String code) {
        this.noPlace = noPlace;
        this.code = code;
    }

    @Id
    @GeneratedValue
    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getNoplace() {
        return noPlace;
    }

    public void setNoplace(String noplace) {
        this.noPlace = noplace;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
    
    @ManyToOne
    @JoinColumn(name = "event_id")
    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    @ManyToOne
    @JoinColumn(name = "user_id")
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDatePurschased() {
        return datePurschased;
    }

    public void setDatePurschased(Date datePurschased) {
        this.datePurschased = datePurschased;
    }

    public void changeStatus(String status) {
        this.status = status;
    }
}
