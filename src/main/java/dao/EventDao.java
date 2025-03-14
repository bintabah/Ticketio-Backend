package dao;

import java.util.List;
import domain.Event;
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
        return EntityManagerHelper.getEntityManager().createQuery("Select e From Event e", Event.class).getResultList();
    }

    /**
     * Get an event by its ID
     * @param id
     * @return Return the event
     */
    public Event getEventById(Long id) {
        return EntityManagerHelper.getEntityManager().find(Event.class, id);
    }

    /**
     * Save a new event in the database
     */
    public void saveEvent(Event event) {
        EntityManagerHelper.beginTransaction();
        EntityManagerHelper.getEntityManager().persist(event);
        EntityManagerHelper.commit();
    }

    /**
     * Delete an event by its ID
     */
    public void deleteEvent(Long id) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        Event event = em.find(Event.class, id);
        if (event != null) {
            em.remove(event);
        }
        EntityManagerHelper.commit();
    }

    /**
     * Update an event
     */ 
    public void updateEvent(Event event) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        em.merge(event);
        EntityManagerHelper.commit();
    }

    /**
     * Partially update an event
     */
    public void partialUpdateEvent(Event event) {
        EntityManager em = EntityManagerHelper.getEntityManager();                                                         
        if (!em.getTransaction().isActive()) {
            em.getTransaction().begin();
        };
        Event eventToUpdate = em.find(Event.class, event.getEventId());
        if (eventToUpdate != null) {
            if (event.getLabel() != null) {
                eventToUpdate.setLabel(event.getLabel());
            }
            if (event.getDate() != null) {
                eventToUpdate.setDate(event.getDate());
            }
            if (event.getPlace() != null) {
                eventToUpdate.setPlace(event.getPlace());
            }
            if (event.getPrice() != 0) {
                eventToUpdate.setPrice(event.getPrice());
            }
            if (event.getDescription() != null) {
                eventToUpdate.setDescription(event.getDescription());
            }
            if (event.getCapacity() != 0) {
                eventToUpdate.setCapacity(event.getCapacity());
            }
            if (event.getStatus() != null) {
                eventToUpdate.setStatus(event.getStatus());
            }
            if (event.getPopularity() != 0) {
                eventToUpdate.setPopularity(event.getPopularity());
            }
        }
        EntityManagerHelper.commit();
    }
}