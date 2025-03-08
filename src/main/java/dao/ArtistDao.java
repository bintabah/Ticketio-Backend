package dao;

import java.util.List;

import domain.Artist;
import jakarta.persistence.EntityManager;
import jpa.EntityManagerHelper;

public class ArtistDao {
    public List<Artist> getAllArtists() {
        return EntityManagerHelper.getEntityManager().createQuery("Select a From Artist a", Artist.class).getResultList();
    }

    public Artist getArtistById(Long id) {
        return EntityManagerHelper.getEntityManager().find(Artist.class, id);
    }

    public void saveArtist(Artist artist) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        em.persist(artist);
        EntityManagerHelper.commit();
    }

    public void deleteArtist(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        Artist artist = em.find(Artist.class, id);
        if (artist != null) {
            em.remove(artist);
        }
        EntityManagerHelper.commit();
    }
}
