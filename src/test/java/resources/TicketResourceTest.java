package resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import dao.EventDao;
import dao.GenericDao;
import dao.TicketDao;
import dao.UserDao;
import domain.Event;
import domain.Ticket;
import domain.User;
import dto.TicketDto;
import jakarta.ws.rs.core.Response;
import jpa.EntityManagerHelper;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TicketResourceTest {
    private TicketDao ticketDao;
    private EventDao eventDao;
    private UserDao userDao;
    private GenericDao genericDao;
    private TicketResource ticketResource;
    
    private Event testEvent;
    private User testUser;
    
    @BeforeAll
    public void setUp() {
        genericDao = new GenericDao();

        try {
            EntityManagerHelper.rollback();
        } catch (Exception e) {
            e.printStackTrace();
        }
        genericDao.deleteAllData();

        ticketDao = new TicketDao();
        eventDao = new EventDao();
        userDao = new UserDao();
        ticketResource = new TicketResource();
        
        // Create a test event that we'll use across all tests
        testEvent = new Event();
        testEvent.setLabel("Test Concert");
        testEvent.setDate(new Date(System.currentTimeMillis()));
        eventDao.saveEvent(testEvent);
        
        // Create a test user that we'll use across all tests
        testUser = new User();
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        userDao.saveUser(testUser);
    }

    @Test
    public void testGetTicketById() {
        Ticket ticket = new Ticket();
        ticket.setNoplace("A12");
        ticket.setCode("TICK123");
        ticket.setStatus("ACTIVE");
        ticket.setDatePurchased(Date.valueOf(LocalDate.now()));
        ticket.setEvent(testEvent);
        ticket.setUser(testUser);
        ticketDao.saveTicket(ticket);

        Long generatedId = ticket.getTicketId();
        assertNotNull(generatedId, "Ticket ID should be generated");

        Response response = ticketResource.getTicketById(generatedId);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        TicketDto ticketDto = (TicketDto) response.getEntity();
        assertEquals(generatedId, ticketDto.getTicketId());
        assertEquals(ticket.getNoplace(), ticketDto.getNoPlace());
        assertEquals(ticket.getCode(), ticketDto.getCode());
        assertEquals(ticket.getStatus(), ticketDto.getStatus());
        assertEquals(ticket.getDatePurchased().toString(), ticketDto.getDatePurchased());
        assertEquals(testEvent.getEventId(), ticketDto.getEventId());
        assertEquals(testUser.getUserId(), ticketDto.getUserId());
    }

    @Test
    public void testGetTicketByIdNotFound() {
        Response response = ticketResource.getTicketById(999L);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }

    @Test
    public void testGetAllTickets() {
        genericDao.deleteAllData();
        
        // Need to recreate our test entities since we deleted all data
        testEvent = new Event();
        testEvent.setLabel("Test Concert");
        testEvent.setDate(new Date(System.currentTimeMillis()));
        eventDao.saveEvent(testEvent);
        
        testUser = new User();
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        userDao.saveUser(testUser);
        
        // Create first ticket
        Ticket ticket1 = new Ticket();
        ticket1.setNoplace("A12");
        ticket1.setCode("TICK123");
        ticket1.setStatus("ACTIVE");
        ticket1.setDatePurchased(Date.valueOf(LocalDate.now()));
        ticket1.setEvent(testEvent);
        ticket1.setUser(testUser);
        ticketDao.saveTicket(ticket1);
        Long id1 = ticket1.getTicketId();
        
        // Create second ticket
        Ticket ticket2 = new Ticket();
        ticket2.setNoplace("B34");
        ticket2.setCode("TICK456");
        ticket2.setStatus("PENDING");
        ticket2.setDatePurchased(Date.valueOf(LocalDate.now().minusDays(1)));
        ticket2.setEvent(testEvent);
        ticket2.setUser(testUser);
        ticketDao.saveTicket(ticket2);
        Long id2 = ticket2.getTicketId();

        List<TicketDto> ticketDtos = ticketResource.getAllTickets();

        boolean foundTicket1 = false;
        boolean foundTicket2 = false;
        
        for (TicketDto dto : ticketDtos) {
            if (dto.getTicketId().equals(id1)) {
                foundTicket1 = true;
                assertEquals("A12", dto.getNoPlace());
                assertEquals("TICK123", dto.getCode());
                assertEquals("ACTIVE", dto.getStatus());
            }
            if (dto.getTicketId().equals(id2)) {
                foundTicket2 = true;
                assertEquals("B34", dto.getNoPlace());
                assertEquals("TICK456", dto.getCode());
                assertEquals("PENDING", dto.getStatus());
            }
        }
        
        assertTrue(foundTicket1, "First ticket should be found");
        assertTrue(foundTicket2, "Second ticket should be found");
    }

    @Test
    public void testCreateTicket() {
        // Create a DTO to send to the resource
        TicketDto ticketDto = new TicketDto();
        ticketDto.setNoPlace("C56");
        ticketDto.setCode("TICK789");
        ticketDto.setStatus("ACTIVE");
        ticketDto.setDatePurchased(LocalDate.now().toString());
        ticketDto.setEventId(testEvent.getEventId());
        ticketDto.setUserId(testUser.getUserId());

        Response response = ticketResource.createTicket(ticketDto);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        TicketDto createdTicketDto = (TicketDto) response.getEntity();
        assertNotNull(createdTicketDto.getTicketId(), "Ticket ID should be generated");
        assertEquals(ticketDto.getNoPlace(), createdTicketDto.getNoPlace());
        assertEquals(ticketDto.getCode(), createdTicketDto.getCode());
        assertEquals(ticketDto.getStatus(), createdTicketDto.getStatus());
        assertEquals(ticketDto.getDatePurchased(), createdTicketDto.getDatePurchased());
        assertEquals(testEvent.getEventId(), createdTicketDto.getEventId());
        assertEquals(testUser.getUserId(), createdTicketDto.getUserId());
    }

    @Test
    public void testUpdateTicket() {
        // Create initial ticket
        Ticket ticket = new Ticket();
        ticket.setNoplace("D78");
        ticket.setCode("TICKOLD");
        ticket.setStatus("PENDING");
        ticket.setDatePurchased(Date.valueOf(LocalDate.now().minusDays(5)));
        ticket.setEvent(testEvent);
        ticket.setUser(testUser);
        ticketDao.saveTicket(ticket);
        
        Long generatedId = ticket.getTicketId();
        assertNotNull(generatedId, "Ticket ID should be generated");

        // Create update data
        TicketDto updatedTicketDto = new TicketDto();
        updatedTicketDto.setNoPlace("D79");
        updatedTicketDto.setCode("TICKNEW");
        updatedTicketDto.setStatus("ACTIVE");
        updatedTicketDto.setDatePurchased(LocalDate.now().toString());
        updatedTicketDto.setEventId(testEvent.getEventId());
        updatedTicketDto.setUserId(testUser.getUserId());

        Response response = ticketResource.updateTicket(generatedId, updatedTicketDto);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        TicketDto ticketDto = (TicketDto) response.getEntity();
        assertEquals(generatedId, ticketDto.getTicketId());
        assertEquals(updatedTicketDto.getNoPlace(), ticketDto.getNoPlace());
        assertEquals(updatedTicketDto.getCode(), ticketDto.getCode());
        assertEquals(updatedTicketDto.getStatus(), ticketDto.getStatus());
        assertEquals(updatedTicketDto.getDatePurchased(), ticketDto.getDatePurchased());
    }

    @Test
    public void testPartialUpdateTicket() {
        // Create initial ticket
        Ticket ticket = new Ticket();
        ticket.setNoplace("E90");
        ticket.setCode("TICKPART");
        ticket.setStatus("PENDING");
        ticket.setDatePurchased(Date.valueOf(LocalDate.now().minusDays(2)));
        ticket.setEvent(testEvent);
        ticket.setUser(testUser);
        ticketDao.saveTicket(ticket);
        
        Long generatedId = ticket.getTicketId();
        assertNotNull(generatedId, "Ticket ID should be generated");

        // Create partial update data - only updating status
        TicketDto partialTicketDto = new TicketDto();
        partialTicketDto.setStatus("COMPLETED");

        Response response = ticketResource.partialUpdateTicket(generatedId, partialTicketDto);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        TicketDto ticketDto = (TicketDto) response.getEntity();
        assertEquals(generatedId, ticketDto.getTicketId());
        // Only status should change
        assertEquals(partialTicketDto.getStatus(), ticketDto.getStatus());
        // Other fields should remain the same
        assertEquals(ticket.getNoplace(), ticketDto.getNoPlace());
        assertEquals(ticket.getCode(), ticketDto.getCode());
        assertEquals(ticket.getDatePurchased().toString(), ticketDto.getDatePurchased());
    }

    @Test
    public void testDeleteTicket() {
        // Create ticket to delete
        Ticket ticket = new Ticket();
        ticket.setNoplace("F12");
        ticket.setCode("TICKDEL");
        ticket.setStatus("ACTIVE");
        ticket.setDatePurchased(Date.valueOf(LocalDate.now()));
        ticket.setEvent(testEvent);
        ticket.setUser(testUser);
        ticketDao.saveTicket(ticket);
        
        Long generatedId = ticket.getTicketId();
        assertNotNull(generatedId, "Ticket ID should be generated");

        Response response = ticketResource.deleteTicket(generatedId);

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertNull(ticketDao.getTicketById(generatedId), "Ticket should be deleted");
    }
    
    @Test
    public void testInvalidEventOrUser() {
        // Test creating a ticket with invalid event ID
        TicketDto invalidEventTicketDto = new TicketDto();
        invalidEventTicketDto.setNoPlace("G34");
        invalidEventTicketDto.setCode("TICKINV");
        invalidEventTicketDto.setStatus("ACTIVE");
        invalidEventTicketDto.setDatePurchased(LocalDate.now().toString());
        invalidEventTicketDto.setEventId(999L); // Invalid event ID
        invalidEventTicketDto.setUserId(testUser.getUserId());

        Response response = ticketResource.createTicket(invalidEventTicketDto);
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        
        // Test creating a ticket with invalid user ID
        TicketDto invalidUserTicketDto = new TicketDto();
        invalidUserTicketDto.setNoPlace("G34");
        invalidUserTicketDto.setCode("TICKINV");
        invalidUserTicketDto.setStatus("ACTIVE");
        invalidUserTicketDto.setDatePurchased(LocalDate.now().toString());
        invalidUserTicketDto.setEventId(testEvent.getEventId());
        invalidUserTicketDto.setUserId(999L); // Invalid user ID

        response = ticketResource.createTicket(invalidUserTicketDto);
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
    }

    @AfterAll
    public void cleanUp() {
        GenericDao finalGenericDao = new GenericDao();
        
        try {
            // Make sure any transactions are rolled back
            try {
                EntityManagerHelper.rollback();
            } catch (Exception e) {
                // Ignore - just making sure we're clean
            }
            
            finalGenericDao.deleteAllData();
        } catch (Exception e) {
            System.err.println("Cleanup failed: " + e.getMessage());
        }
    }
}