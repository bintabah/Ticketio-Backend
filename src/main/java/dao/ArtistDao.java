package dao;

import java.util.List;

import domain.Artist;
import jakarta.persistence.EntityManager;
import jpa.EntityManagerHelper;

/**
 * ArtistDao class
 */
public class ArtistDao {
    /**
     * Return a list of artists
     */
    public List<Artist> getAllArtists() {
        return EntityManagerHelper.getEntityManager().createQuery("Select a From Artist a", Artist.class).getResultList();
    }

    /**
     * Get an artist by its ID
     * @param id
     * @return Return the artist
     */
    public Artist getArtistById(Long id) {
        return EntityManagerHelper.getEntityManager().find(Artist.class, id);
    }

    /**
     * Save a new artist in the database
     */
    public void saveArtist(Artist artist) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        }
        em.persist(artist);
        EntityManagerHelper.commit();
    }

    /**
     * Delete an artist by its ID
     */
    public void deleteArtist(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        Artist artist = em.find(Artist.class, id);
        if (artist != null) {
            em.remove(artist);
        }
        EntityManagerHelper.commit();
    }
    
    /**
     * Update an artist
     */
    public void updateArtist(Artist artist) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        }
        Artist existingArtist = em.find(Artist.class, artist.getArtistId());
        if (existingArtist != null) {
            if (artist.getName() != null) {
                existingArtist.setName(artist.getName());
            }
            if (artist.getGenre() != null) {
                existingArtist.setGenre(artist.getGenre());
            }
            em.flush();
            em.refresh(existingArtist);
        }
        EntityManagerHelper.commit();
    }
}
