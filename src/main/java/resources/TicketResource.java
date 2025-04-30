package resources;

import java.sql.Date;
import java.util.List;
import java.util.stream.Collectors;

import dao.EventDao;
import dao.TicketDao;
import dao.UserDao;
import domain.Event;
import domain.Ticket;
import domain.User;
import dto.TicketDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Tickets", description = "API to manage tickets")
public class TicketResource {

    private TicketDao ticketDao = new TicketDao();

    @GET
    @Path("/{id}")
    @Operation(summary = "Get a ticket by ID", description = "Returns a specific ticket")
    @ApiResponse(responseCode = "200", description = "Ticket found")
    @ApiResponse(responseCode = "404", description = "Ticket not found")
    public Response getTicketById(@PathParam("id") Long id) {
        Ticket ticket = ticketDao.getTicketById(id);
        if (ticket == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new TicketDto(ticket)).build();
    }

    @GET
    @Operation(summary = "Get all tickets", description = "Returns all tickets")
    @ApiResponse(responseCode = "200", description = "Success")
    public List<TicketDto> getAllTickets() {
        return ticketDao.getAllTickets()
                        .stream()
                        .map(TicketDto::new)
                        .collect(Collectors.toList());
    }

    @POST
    @Operation(summary = "Create a ticket", description = "Create a new ticket")
    @ApiResponse(responseCode = "201", description = "Ticket created")
    public Response createTicket(TicketDto ticketDto) {
        Ticket ticket = new Ticket();
        ticket.setNoplace(ticketDto.getNoPlace());
        ticket.setCode(ticketDto.getCode());
        ticket.setStatus(ticketDto.getStatus());
        ticket.setDatePurchased(Date.valueOf(ticketDto.getDatePurchased())); 
    
        EventDao eventDao = new EventDao();
        UserDao userDao = new UserDao();
        Event event = eventDao.getEventById(ticketDto.getEventId());
        User user = userDao.getUserById(ticketDto.getUserId());
    
        if (event == null || user == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Event or User not found").build();
        }
    
        ticket.setEvent(event);
        ticket.setUser(user);
    
        ticketDao.saveTicket(ticket);
        return Response.status(Response.Status.CREATED).entity(new TicketDto(ticket)).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update a ticket", description = "Update a ticket")
    @ApiResponse(responseCode = "200", description = "Ticket updated")
    @ApiResponse(responseCode = "404", description = "Ticket not found")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response updateTicket(@PathParam("id") Long id, TicketDto ticketDto) {
        try {
            if (id == null || ticketDto == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                             .entity("Invalid input: ID and ticket must not be null")
                             .build();
            }

            Ticket ticket = ticketDao.getTicketById(id);
            if (ticket == null) {
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("Ticket with ID " + id + " not found")
                             .build();
            }

            // Update only non-null fields
            if (ticketDto.getNoPlace() != null) {
                ticket.setNoplace(ticketDto.getNoPlace());
            }
            if (ticketDto.getCode() != null) {
                ticket.setCode(ticketDto.getCode());
            }
            if (ticketDto.getStatus() != null) {
                ticket.setStatus(ticketDto.getStatus());
            }
            if (ticketDto.getDatePurchased() != null) {
                ticket.setDatePurchased(Date.valueOf(ticketDto.getDatePurchased()));
            }

            // Update relationships if provided
            if (ticketDto.getEventId() != null) {
                EventDao eventDao = new EventDao();
                Event event = eventDao.getEventById(ticketDto.getEventId());
                if (event == null) {
                    return Response.status(Response.Status.BAD_REQUEST)
                                 .entity("Event with ID " + ticketDto.getEventId() + " not found")
                                 .build();
                }
                ticket.setEvent(event);
            }

        if (ticketDto.getUserId() != null) {
            UserDao userDao = new UserDao();
            User user = userDao.getUserById(ticketDto.getUserId());
            if (user == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                            .entity("User with ID " + ticketDto.getUserId() + " not found")
                            .build();
            }
            ticket.setUser(user);
        }

            Ticket updatedTicket = ticketDao.updateTicket(ticket);
            if (updatedTicket == null) {
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("Ticket with ID " + id + " not found")
                             .build();
            }

            return Response.ok(new TicketDto(updatedTicket)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error updating ticket: " + e.getMessage())
                         .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete a ticket", description = "Delete a ticket")
    @ApiResponse(responseCode = "204", description = "Ticket deleted")
    public Response deleteTicket(@PathParam("id") Long id) {
        Ticket ticket = ticketDao.getTicketById(id);
        if (ticket == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Ticket not found").build();
        }
    
        ticketDao.deleteTicket(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
