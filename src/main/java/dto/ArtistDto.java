package dto;

import domain.Artist;

public class ArtistDto {

    private String name;
    private String genre;

    public ArtistDto() {
    }

    public ArtistDto(Artist artist) {
        this.name = artist.getName();
        this.genre = artist.getGenre();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }
    
}
