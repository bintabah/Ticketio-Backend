package dto;

import domain.Artist;

public class ArtistDto {

    private Long artistId;
    private String name;
    private String genre;

    public ArtistDto() {
    }

    public Long getArtistId() {
        return artistId;
    }

    public ArtistDto(Artist artist) {
        this.name = artist.getName();
        this.genre = artist.getGenre();
        this.artistId = artist.getArtistId();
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

    public void setArtistId(Long artistId) {
        this.artistId = artistId;
    }
    
}
