package domain;

import java.util.List;
import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;

@Entity
/**
 * Event class
 */
@Table(name = "Event")
@NamedQuery(
    name = "Event.findUpcomingWithTicketCountAndArtists",
    query = "SELECT e, COUNT(t), GROUP_CONCAT(a.name) " +
            "FROM Event e " +
            "LEFT JOIN e.tickets t " +
            "LEFT JOIN e.artist a " +
            "WHERE e.date >= CURRENT_DATE " +
            "GROUP BY e.eventId " +
            "ORDER BY e.popularity DESC"
)
public class Event {
    private Long eventId;
    private String label;
    private Date date;
    private String place;
    private double price;
    private String description;
    private int capacity;
    private String status;
    private int popularity;

    private Artist artist;
    private List<Ticket> tickets;

    /**
     * Default constructor
     */
    public Event() {}

    /**
     * @param label
     * @param date
     * @param place
     * @param price
     * @param description
     * @param capacity
     * @param status
     * @param popularity
     * Define the event with itss label, date, place, price, description, capacity, status and popularity
     */
    public Event(String label, Date date, String place, double price,
                 String description, int capacity, String status, int popularity) {
        this.label = label;
        this.date = date;
        this.place = place;
        this.price = price;
        this.description = description;
        this.capacity = capacity;
        this.status = status;
        this.popularity = popularity;
    }

    @Id
    @GeneratedValue
    /**
     * @return
     * Return the event id
     */
    public Long getEventId() {
        return eventId;
    }

    /**
     * @param eventId
     * Define the event id
     */
    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    /**
     * @return
     * Return the event label
     */
    public String getLabel() {
        return label;
    }

    /**
     * @param label
     * Define the event label
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * @return
     * Return the event date
     */
    public Date getDate() {
        return date;
    }

    /**
     * @param date
     * Define the event date
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * @return
     * Return the event place
     */
    public String getPlace() {
        return place;
    }

    /**
     * @param place
     * Define the event place
     */
    public void setPlace(String place) {
        this.place = place;
    }

    /**
     * @return
     * Return the event price
     */
    public double getPrice() {
        return price;
    }

    /**
     * @param price
     * Define the event price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * @return
     * Return the event description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description
     * Define the event description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return
     * Return the event capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * @param capacity
     * Define the event capacity
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * @return
     * Return the event status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status
     * Define the event status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return
     * Return the event popularity
     */
    public int getPopularity() {
        return popularity;
    }

    /**
     * @param popularity
     * Define the event popularity
     */
    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "artist_id")
    /**
     * @return
     * Return the artist of the event
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * @param artist
     * Define the artist of the event
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    @OneToMany(mappedBy = "event", cascade = CascadeType.PERSIST)
    /**
     * @return
     * Return the tickets of the event
     */
    public List<Ticket> getTickets() {
        return tickets;
    }

    /**
     * @param tickets
     * Define the tickets of the event
     */
    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    /**
     * @param ticket
     * Add a ticket to the event
     */
    public void addTicket(Ticket ticket) {
        this.tickets.add(ticket);
    }
}
