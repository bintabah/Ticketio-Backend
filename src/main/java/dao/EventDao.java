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
        EntityManagerHelper.beginTransaction();
        Event event = em.find(Event.class, id);
        if (event != null) {
            em.remove(event);
        }
        EntityManagerHelper.commit();
    }
}