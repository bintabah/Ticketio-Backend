package dao;

import java.util.List;
import domain.Event;
import domain.Artist;
import jakarta.persistence.EntityManager;
import jpa.EntityManagerHelper;

/**
 * EventDao class
 */
public class EventDao {
    /**
     * Return a list of events
     */
    public List<Event> getAllEvents() {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            return em.createQuery("Select e From Event e", Event.class)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Get an event by its ID
     * @param id
     * @return Return the event
     */
    public Event getEventById(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        try {
            List<Event> results = em.createQuery("Select e From Event e where e.eventId = :id", Event.class)
                    .setParameter("id", id)
                    .setHint("jakarta.persistence.cache.retrieveMode", "BYPASS")
                    .getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    public void saveEvent(Event event) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            // If there's an artist reference, get the managed entity
            if (event.getArtist() != null && event.getArtist().getArtistId() != null) {
                Artist managedArtist = em.find(Artist.class, event.getArtist().getArtistId());
                if (managedArtist == null) {
                    throw new IllegalArgumentException("Referenced artist does not exist");
                }
                event.setArtist(managedArtist);
            }
            
            em.persist(event);
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }
    
    public Event updateEvent(Event event) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        
        try {
            Event existingEvent = em.find(Event.class, event.getEventId());
            if (existingEvent == null) {
                EntityManagerHelper.rollback();
                return null;
            }
    
            // Update only non-null fields
            if (event.getLabel() != null) {
                existingEvent.setLabel(event.getLabel());
            }
            if (event.getDate() != null) {
                existingEvent.setDate(event.getDate());
            }
            if (event.getPlace() != null) {
                existingEvent.setPlace(event.getPlace());
            }
            if (event.getPrice() != 0) {
                existingEvent.setPrice(event.getPrice());
            }
            if (event.getDescription() != null) {
                existingEvent.setDescription(event.getDescription());
            }
            if (event.getCapacity() != 0) {
                existingEvent.setCapacity(event.getCapacity());
            }
            if (event.getStatus() != null) {
                existingEvent.setStatus(event.getStatus());
            }
            if (event.getPopularity() != 0) {
                existingEvent.setPopularity(event.getPopularity());
            }
            if (event.getArtist() != null) {
                Artist managedArtist = em.find(Artist.class, event.getArtist().getArtistId());
                if (managedArtist == null) {
                    throw new IllegalArgumentException("Referenced artist does not exist");
                }
                existingEvent.setArtist(managedArtist);
            }
    
            // Merge the changes and ensure they are written to database
            Event mergedEvent = em.merge(existingEvent);
            em.flush();
            EntityManagerHelper.commit();
            
            return mergedEvent;
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    /**
     * Delete an event by its ID
     */
    public void deleteEvent(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();
        EntityManagerHelper.beginTransaction();
        try {
            Event event = em.find(Event.class, id);
            if (event != null) {
                em.remove(event);
            }
            EntityManagerHelper.commit();
        } catch (Exception e) {
            EntityManagerHelper.rollback();
            throw e;
        } finally {
            EntityManagerHelper.clearPersistenceContext();
        }
    }

    
}