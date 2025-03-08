package dao;

import java.util.List;
import domain.Event;
import jakarta.persistence.EntityManager;
import jpa.EntityManagerHelper;

public class EventDao {
    /**
     * Return a list of events
     */
    public List<Event> getAllEvents() {
        return EntityManagerHelper.getEntityManager().createQuery("Select e From Event e", Event.class).getResultList();
    }

    public Event getEventById(Long id) {
        return EntityManagerHelper.getEntityManager().find(Event.class, id);
    }
    public void createEvent(Event event) {
        EntityManagerHelper.beginTransaction();
        EntityManagerHelper.getEntityManager().persist(event);
        EntityManagerHelper.commit();
    }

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