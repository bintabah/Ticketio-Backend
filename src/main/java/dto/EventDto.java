package dto;

import java.text.SimpleDateFormat;

import domain.Event;

public class EventDto {
    private Long eventId;
    private String label;
    private String date;
    private String place;
    private double price;
    private String description;
    private int capacity;
    private String status;
    private int popularity;
    private Long artistId;

    public EventDto(Event event) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.eventId = event.getEventId();
        this.label = event.getLabel();
        this.date = (event.getDate() != null) ? sdf.format(event.getDate()) : "No Date";
        this.place = event.getPlace();
        this.price = event.getPrice();
        this.description = event.getDescription();
        this.capacity = event.getCapacity();
        this.status = event.getStatus();
        this.popularity = event.getPopularity();
        this.artistId = event.getArtist() != null ? event.getArtist().getArtistId() : null;
    }
    
    public Long getEventId() { return eventId; }
    public String getLabel() { return label; }
    public String getDate() { return date; }
    public String getPlace() { return place; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public int getCapacity() { return capacity; }
    public String getStatus() { return status; }
    public int getPopularity() { return popularity; }
    public Long getArtistId() { return artistId; }
}
