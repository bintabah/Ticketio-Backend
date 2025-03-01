package dao;

import java.util.List;

import domain.Artist;
import jpa.EntityManagerHelper;

public class ArtistDao {
    public List<Artist> getAllArtists() {
        return EntityManagerHelper.getEntityManager().createQuery("Select a From Artist a", Artist.class).getResultList();
    }
}
