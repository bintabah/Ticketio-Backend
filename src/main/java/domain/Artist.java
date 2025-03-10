package domain;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
/**
 * Artist class
 */
public class Artist {
    private Long artistId;
    private String name;
    private String genre;
    private List<Event> events;

    /**
     * Default constructor
     */
    public Artist() {
    }

    /**
     * @param name
     * @param genre
     * Define the artist name and genre
     */
    public Artist(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }

    @Id
    @GeneratedValue
    /**
     * @return
     * Return the artist id
     */
	public Long getArtistId() {
		return artistId;
	}

    /**
     * @param artistId
     * Define the artist id
     */
    public void setArtistId(Long artistId) {
        this.artistId = artistId;
    }

    /**
     * @return
     * Return the artist name
     */
    public String getName() {
        return name;
    }

    /**
     * @param artistName
     * Define the artist name
     */
    public void setName(String artistName) {
        this.name = artistName;
    }

    /**
     * @return
     * Return the artist genre
     */
    public String getGenre() {
        return genre;
    }

    /**
     * @param artistGenre
     * Define the artist genre
     */
    public void setGenre(String artistGenre) {
        this.genre = artistGenre;
    }

    @OneToMany(mappedBy = "artist", cascade = CascadeType.PERSIST)
    /**
     * @return
     * Return the artist events
     */
    public List<Event> getEvents() {
        return events;
    }

    /**
     * @param artistEvents
     * Define the artist events
     */
    public void setEvents(List<Event> artistEvents) {
        this.events = artistEvents;
    }

    /**
     * @param event
     * Add an event to the artist
     */
    public void addEvent(Event event) {
        this.events.add(event);
    }
}
