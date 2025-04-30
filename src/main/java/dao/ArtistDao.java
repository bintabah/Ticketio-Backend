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
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            return em.createQuery("Select a From Artist a", Artist.class)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Get an artist by its ID
     * @param id
     * @return Return the artist
     */
    public Artist getArtistById(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            List<Artist> results = em.createQuery("Select a From Artist a where a.artistId = :id", Artist.class)
                    .setParameter("id", id)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Save a new artist in the database
     */
    public void saveArtist(Artist artist) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            em.persist(artist);
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Delete an artist by its ID
     */
    public void deleteArtist(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            Artist artist = em.find(Artist.class, id);
            if (artist != null) {
                em.remove(artist);
            }
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }
    
    /**
     * Update an artist
     * @return The updated artist entity
     */
    public Artist updateArtist(Artist artist) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        
        try {
            Artist existingArtist = em.find(Artist.class, artist.getArtistId());
            if (existingArtist == null) {
                System.err.println("Error in ArtistDao.updateArtist: Artist with ID " + artist.getArtistId() + " not found");
                EntityManagerHelper.rollback();
                return null;
            }

            // Update only non-null fields
            if (artist.getName() != null) {
                existingArtist.setName(artist.getName());
            }
            if (artist.getGenre() != null) {
                existingArtist.setGenre(artist.getGenre());
            }
            if (artist.getEvents() != null) {
                existingArtist.setEvents(artist.getEvents());
            }

            // Merge the changes and ensure they are written to database
            Artist mergedArtist = em.merge(existingArtist);
            em.flush();
            EntityManagerHelper.commit();
            
            return mergedArtist;
        } catch (Exception e) {
            System.err.println("Error in ArtistDao.updateArtist: " + e.getMessage());
            e.printStackTrace(); // Print full stack trace for debugging
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }
}
