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
}
