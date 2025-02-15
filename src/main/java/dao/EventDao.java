package dao;

import java.util.List;
import domain.Event;
import jpa.EntityManagerHelper;

public class EventDao {
    /**
     * Return a list of events
     */
    public List<Event> getAllEvents() {
        return EntityManagerHelper.getEntityManager().createQuery("Select e From Event e", Event.class).getResultList();
    }

    public void createEvent(Event event) {
        EntityManagerHelper.beginTransaction();
        EntityManagerHelper.getEntityManager().persist(event);
        EntityManagerHelper.commit();
    }
}