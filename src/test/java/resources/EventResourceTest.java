// package resources;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertNull;

// import java.util.Date;
// import java.util.List;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.BeforeAll;
// import org.junit.jupiter.api.Test;

// import dao.EventDao;
// import domain.Event;
// import dto.EventDto;
// import jakarta.ws.rs.core.Response;

// public class EventResourceTest {
//     private static EventDao eventDao;
//     private static EventResource eventResource;
    
//     @BeforeAll
//     public static void setUp() {
//         eventDao = new EventDao();
//         eventResource = new EventResource();
//         eventDao.deleteAllEvents();
//     }

//     @Test
//     public void testGetEventById() {
//         Event event = new Event();
//         event.setEventId(1L);
//         event.setLabel("Concert Test");
//         event.setDate(new Date());
//         event.setPlace("Paris");
//         event.setPrice(25.0);
//         event.setDescription("Test description");
//         event.setCapacity(1000);
//         event.setStatus("SCHEDULED");
//         event.setPopularity(80);
//         eventDao.saveEvent(event);

//         Response response = eventResource.getEventById(1L);

//         assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
//         EventDto eventDto = (EventDto) response.getEntity();
//         assertEquals(event.getEventId(), eventDto.getEventId());
//         assertEquals(event.getLabel(), eventDto.getLabel());
//         assertEquals(event.getDate(), eventDto.getDate());
//         assertEquals(event.getPlace(), eventDto.getPlace());
//         assertEquals(event.getPrice(), eventDto.getPrice(), 0.001);
//         assertEquals(event.getDescription(), eventDto.getDescription());
//     }

//     @Test
//     public void testGetEventByIdNotFound() {
//         Response response = eventResource.getEventById(999L);
//         assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
//     }

//     @Test
//     public void testGetAllEvents() {
//         Event event1 = new Event();
//         event1.setEventId(1L);
//         event1.setLabel("Concert Test 1");
//         event1.setDate(new Date());
//         event1.setPlace("Paris");
//         event1.setPrice(25.0);
//         event1.setDescription("Test description 1");
//         event1.setCapacity(1000);
//         event1.setStatus("SCHEDULED");
//         event1.setPopularity(80);
//         eventDao.saveEvent(event1);

//         Event event2 = new Event();
//         event2.setEventId(2L);
//         event2.setLabel("Concert Test 2");
//         event2.setDate(new Date());
//         event2.setPlace("Lyon");
//         event2.setPrice(30.0);
//         event2.setDescription("Test description 2");
//         event2.setCapacity(500);
//         event2.setStatus("SCHEDULED");
//         event2.setPopularity(70);
//         eventDao.saveEvent(event2);

//         // Test the endpoint
//         List<EventDto> eventDtos = eventResource.getAllEvents();

//         assertEquals(2, eventDtos.size());
        
//         // Check first event
//         assertEquals(event1.getEventId(), eventDtos.get(0).getEventId());
//         assertEquals(event1.getLabel(), eventDtos.get(0).getLabel());
//         assertEquals(event1.getPlace(), eventDtos.get(0).getPlace());
        
//         // Check second event
//         assertEquals(event2.getEventId(), eventDtos.get(1).getEventId());
//         assertEquals(event2.getLabel(), eventDtos.get(1).getLabel());
//         assertEquals(event2.getPlace(), eventDtos.get(1).getPlace());
//     }

//     @Test
//     public void testCreateEvent() {
//         // Create a new event with correct properties
//         Event event = new Event();
//         event.setLabel("New Concert");
//         event.setDate(new Date());
//         event.setPlace("Marseille");
//         event.setPrice(35.0);
//         event.setDescription("New concert description");
//         event.setCapacity(2000);
//         event.setStatus("SCHEDULED");
//         event.setPopularity(90);

//         // Test the endpoint
//         Response response = eventResource.createEvent(event);

//         assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
//         EventDto eventDto = (EventDto) response.getEntity();
//         assertNotNull(eventDto.getEventId());
//         assertEquals(event.getLabel(), eventDto.getLabel());
//         assertEquals(event.getDate(), eventDto.getDate());
//         assertEquals(event.getPlace(), eventDto.getPlace());
//         assertEquals(event.getPrice(), eventDto.getPrice(), 0.001);
//     }

//     @Test
//     public void testUpdateEvent() {
//         // Create initial event
//         Event event = new Event();
//         event.setEventId(1L);
//         event.setLabel("Initial Concert");
//         event.setDate(new Date());
//         event.setPlace("Paris");
//         event.setPrice(25.0);
//         event.setDescription("Initial description");
//         event.setCapacity(1000);
//         event.setStatus("SCHEDULED");
//         event.setPopularity(80);
//         eventDao.saveEvent(event);

//         // Create updated event data
//         Event updatedEvent = new Event();
//         updatedEvent.setLabel("Updated Concert");
//         updatedEvent.setDate(new Date());
//         updatedEvent.setPlace("Nice");
//         updatedEvent.setPrice(40.0);
//         updatedEvent.setDescription("Updated description");
//         updatedEvent.setCapacity(1500);
//         updatedEvent.setStatus("CONFIRMED");
//         updatedEvent.setPopularity(95);

//         // Test the endpoint
//         Response response = eventResource.updateEvent(1L, updatedEvent);

//         assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
//         EventDto eventDto = (EventDto) response.getEntity();
//         assertEquals(event.getEventId(), eventDto.getEventId());
//         assertEquals(updatedEvent.getLabel(), eventDto.getLabel());
//         assertEquals(updatedEvent.getPlace(), eventDto.getPlace());
//         assertEquals(updatedEvent.getPrice(), eventDto.getPrice(), 0.001);
//     }

//     @Test
//     public void testPartialUpdateEvent() {
//         // Create initial event
//         Event event = new Event();
//         event.setEventId(1L);
//         event.setLabel("Initial Concert");
//         event.setDate(new Date());
//         event.setPlace("Paris");
//         event.setPrice(25.0);
//         event.setDescription("Initial description");
//         event.setCapacity(1000);
//         event.setStatus("SCHEDULED");
//         event.setPopularity(80);
//         eventDao.saveEvent(event);

//         // Create partial update with only some fields
//         Event partialUpdate = new Event();
//         partialUpdate.setLabel("Partially Updated Concert");
//         partialUpdate.setPrice(45.0);

//         // Test the endpoint
//         Response response = eventResource.partialUpdateEvent(1L, partialUpdate);

//         assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
//         EventDto eventDto = (EventDto) response.getEntity();
//         assertEquals(event.getEventId(), eventDto.getEventId());
//         assertEquals(partialUpdate.getLabel(), eventDto.getLabel());
//         // These should remain unchanged
//         assertEquals(event.getDate(), eventDto.getDate());
//         assertEquals(event.getPlace(), eventDto.getPlace());
//         // This should be updated
//         assertEquals(partialUpdate.getPrice(), eventDto.getPrice(), 0.001);
//     }

//     @Test
//     public void testDeleteEvent() {
//         // Create test event
//         Event event = new Event();
//         event.setEventId(1L);
//         event.setLabel("Concert to Delete");
//         event.setDate(new Date());
//         event.setPlace("Toulouse");
//         event.setPrice(15.0);
//         event.setDescription("Event to be deleted");
//         event.setCapacity(800);
//         event.setStatus("SCHEDULED");
//         event.setPopularity(60);
//         eventDao.saveEvent(event);

//         // Test the endpoint
//         Response response = eventResource.deleteEvent(1L);

//         assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
//         assertNull(eventDao.getEventById(1L));
//     }

//     @AfterEach
//     public void cleanUp() {
//         eventDao.deleteAllEvents();
//     }
// }