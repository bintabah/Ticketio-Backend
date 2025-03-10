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
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Tickets", description = "API pour gérer les tickets")
public class TicketResource {

    private TicketDao ticketDao = new TicketDao();

    @GET
    @Path("/{id}")
    @Operation(summary = "Récupérer un ticket par ID", description = "Retourne un ticket spécifique")
    @ApiResponse(responseCode = "200", description = "Ticket trouvé")
    @ApiResponse(responseCode = "404", description = "Ticket non trouvé")
    public Response getTicketById(@PathParam("id") Long id) {
        Ticket ticket = ticketDao.getTicketById(id);
        if (ticket == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new TicketDto(ticket)).build();
    }

    @GET
    @Operation(summary = "Récupérer tous les tickets", description = "Retourne la liste des tickets")
    @ApiResponse(responseCode = "200", description = "Succès")
    public List<TicketDto> getAllTickets() {
        return ticketDao.getAllTickets()
                        .stream()
                        .map(TicketDto::new)
                        .collect(Collectors.toList());
    }

    @POST
    @Operation(summary = "Créer un ticket", description = "Crée un nouveau ticket")
    @ApiResponse(responseCode = "201", description = "Ticket créé")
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
            return Response.status(Response.Status.BAD_REQUEST).entity("Event ou User introuvable").build();
        }
    
        ticket.setEvent(event);
        ticket.setUser(user);
    
        ticketDao.saveTicket(ticket);
        return Response.status(Response.Status.CREATED).entity(new TicketDto(ticket)).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Mettre à jour un ticket", description = "Met à jour un ticket")
    @ApiResponse(responseCode = "200", description = "Ticket mis à jour")
    public Response updateTicket(@PathParam("id") Long id, TicketDto ticketDto) {
        Ticket ticket = ticketDao.getTicketById(id);
        if (ticket == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Ticket introuvable").build();
        }
    
        ticket.setNoplace(ticketDto.getNoPlace());
        ticket.setCode(ticketDto.getCode());
        ticket.setStatus(ticketDto.getStatus());
        ticket.setDatePurchased(Date.valueOf(ticketDto.getDatePurchased()));
    
        EventDao eventDao = new EventDao();
        UserDao userDao = new UserDao();
        Event event = eventDao.getEventById(ticketDto.getEventId());
        User user = userDao.getUserById(ticketDto.getUserId());
    
        if (event == null || user == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Event ou User introuvable").build();
        }
    
        ticket.setEvent(event);
        ticket.setUser(user);
    
        ticketDao.updateTicket(ticket);
        return Response.status(Response.Status.OK).entity(new TicketDto(ticket)).build();
    }

    @PATCH
    @Path("/{id}")
    @Operation(summary = "Mettre à jour partiellement un ticket", description = "Met à jour partiellement un ticket")
    @ApiResponse(responseCode = "200", description = "Ticket mis à jour")
    public Response partialUpdateTicket(@PathParam("id") Long id, TicketDto ticketDto) {
        Ticket ticket = ticketDao.getTicketById(id);
        if (ticket == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Ticket introuvable").build();
        }
    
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
    
        if (ticketDto.getEventId() != null) {
            EventDao eventDao = new EventDao();
            Event event = eventDao.getEventById(ticketDto.getEventId());
            if (event == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("Event introuvable").build();
            }
            ticket.setEvent(event);
        }
    
        if (ticketDto.getUserId() != null) {
            UserDao userDao = new UserDao();
            User user = userDao.getUserById(ticketDto.getUserId());
            if (user == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("User introuvable").build();
            }
            ticket.setUser(user);
        }
    
        ticketDao.updateTicket(ticket);
        return Response.status(Response.Status.OK).entity(new TicketDto(ticket)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Supprimer un ticket", description = "Supprime un ticket")
    @ApiResponse(responseCode = "204", description = "Ticket supprimé")
    public Response deleteTicket(@PathParam("id") Long id) {
        Ticket ticket = ticketDao.getTicketById(id);
        if (ticket == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Ticket introuvable").build();
        }
    
        ticketDao.deleteTicket(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
