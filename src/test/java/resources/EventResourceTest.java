package resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import dao.EventDao;
import dao.GenericDao;
import domain.Event;
import dto.EventDto;
import jakarta.ws.rs.core.Response;
import jpa.EntityManagerHelper;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class EventResourceTest {
    private EventDao eventDao;
    private GenericDao genericDao;
    private EventResource eventResource;

    @BeforeAll
    public void setUp() {
        genericDao = new GenericDao();

        try {
            EntityManagerHelper.rollback();
        } catch (Exception e) {
            e.printStackTrace();
        }
        genericDao.deleteAllData();

        eventDao = new EventDao();
        eventResource = new EventResource();
    }

    @Test
    public void testGetEventById() {
        Event event = new Event();
        event.setLabel("Test Event");
        event.setDate(new Date());
        event.setPlace("Paris");
        event.setPrice(50.0);
        event.setDescription("A test event");
        event.setCapacity(100);
        event.setStatus("Active");
        event.setPopularity(5);
        eventDao.saveEvent(event);

        Long generatedId = event.getEventId();
        assertNotNull(generatedId, "Event ID should be generated");

        Response response = eventResource.getEventById(generatedId);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        EventDto eventDto = (EventDto) response.getEntity();
        assertEquals(generatedId, eventDto.getEventId());
        assertEquals(event.getLabel(), eventDto.getLabel());
        assertEquals(event.getPlace(), eventDto.getPlace());
    }

    @Test
    public void testGetEventByIdNotFound() {
        Response response = eventResource.getEventById(999L);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }

    @Test
    public void testGetAllEvents() {
        genericDao.deleteAllData();

        Event event1 = new Event("Event 1", new Date(), "Lyon", 40.0, "Description 1", 200, "Scheduled", 3);
        eventDao.saveEvent(event1);

        Event event2 = new Event("Event 2", new Date(), "Marseille", 60.0, "Description 2", 300, "Active", 4);
        eventDao.saveEvent(event2);

        List<EventDto> events = eventResource.getAllEvents();

        boolean foundEvent1 = false;
        boolean foundEvent2 = false;

        for (EventDto eventDto : events) {
            if (eventDto.getEventId().equals(event1.getEventId())) {
                foundEvent1 = true;
                assertEquals(event1.getLabel(), eventDto.getLabel());
                assertEquals(event1.getPlace(), eventDto.getPlace());
            }
            if (eventDto.getEventId().equals(event2.getEventId())) {
                foundEvent2 = true;
                assertEquals(event2.getLabel(), eventDto.getLabel());
                assertEquals(event2.getPlace(), eventDto.getPlace());
            }
        }

        assertTrue(foundEvent1, "First event should be found");
        assertTrue(foundEvent2, "Second event should be found");
    }

    @Test
    public void testCreateEvent() {
        Event event = new Event("New Event", new Date(), "Nice", 30.0, "Description", 150, "Active", 7);

        Response response = eventResource.createEvent(event);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        EventDto eventDto = (EventDto) response.getEntity();
        assertNotNull(eventDto.getEventId());
        assertEquals(event.getLabel(), eventDto.getLabel());
        assertEquals(event.getPlace(), eventDto.getPlace());
    }

    @Test
    public void testUpdateEvent() {
        Event event = new Event("Initial Event", new Date(), "Bordeaux", 45.0, "Old description", 180, "Scheduled", 6);
        eventDao.saveEvent(event);

        Long generatedId = event.getEventId();
        assertNotNull(generatedId, "Event ID should be generated");

        Event updatedEvent = new Event("Updated Event", new Date(), "Bordeaux", 55.0, "New description", 200, "Active", 9);

        Response response = eventResource.updateEvent(generatedId, updatedEvent);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        EventDto eventDto = (EventDto) response.getEntity();
        assertEquals(generatedId, eventDto.getEventId());
        assertEquals(updatedEvent.getLabel(), eventDto.getLabel());
        assertEquals(updatedEvent.getPlace(), eventDto.getPlace());
    }

    @Test
    public void testPartialUpdateEvent() {
        Event event = new Event("Partial Event", new Date(), "Nantes", 20.0, "Description", 130, "Scheduled", 2);
        eventDao.saveEvent(event);

        Long generatedId = event.getEventId();
        assertNotNull(generatedId, "Event ID should be generated");

        Event partialUpdate = new Event();
        partialUpdate.setLabel("Partially Updated Event");

        Response response = eventResource.partialUpdateEvent(generatedId, partialUpdate);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        EventDto eventDto = (EventDto) response.getEntity();
        assertEquals(generatedId, eventDto.getEventId());
        assertEquals(partialUpdate.getLabel(), eventDto.getLabel());
        assertEquals(event.getPlace(), eventDao.getEventById(generatedId).getPlace());
    }

    @Test
    public void testDeleteEvent() {
        Event event = new Event("Event to Delete", new Date(), "Toulouse", 35.0, "Description", 250, "Active", 8);
        eventDao.saveEvent(event);

        Long generatedId = event.getEventId();
        assertNotNull(generatedId, "Event ID should be generated");

        Response response = eventResource.deleteEvent(generatedId);

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertNull(eventDao.getEventById(generatedId));
    }

    @AfterAll
    public static void cleanUp() {
        GenericDao finalGenericDao = new GenericDao();
        finalGenericDao.deleteAllData();
    }
}
