package domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
//import jakarta.persistence.ManyToOne;

@Entity
public class Artist {
    private Long id;
    private String name;
    private String genre;

    public Artist() {
    }

    public Artist(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }

    @Id
    @GeneratedValue
	public Long getId() {
		return id;
	}

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String artistName) {
        this.name = artistName;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String artistGenre) {
        this.genre = artistGenre;
    }
}
