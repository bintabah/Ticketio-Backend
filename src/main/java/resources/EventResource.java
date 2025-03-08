package resources;

import java.util.List;
import java.util.stream.Collectors;

import dao.EventDao;
import domain.Event;
import dto.EventDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/events")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Événements", description = "API pour gérer les événements")
public class EventResource {

    private EventDao eventDao = new EventDao();

    @GET
    @Operation(summary = "Récupérer tous les événements", description = "Retourne la liste des événements")
    @ApiResponse(responseCode = "200", description = "Succès")
    public List<EventDto> getAllEvents() {
        return eventDao.getAllEvents()
                       .stream()
                       .map(EventDto::new)
                       .collect(Collectors.toList());
    }

    @POST
    @Operation(summary = "Créer un événement", description = "Crée un nouvel événement")
    @ApiResponse(responseCode = "201", description = "Événement créé")
    public Response createEvent(Event event) {
        eventDao.createEvent(event);
        return Response.status(Response.Status.CREATED).entity(new EventDto(event)).build();
    }
}
