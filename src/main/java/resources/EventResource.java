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
    @Path("/{id}")
    @Operation(summary = "Récupérer un événement par ID", description = "Retourne un événement spécifique")
    @ApiResponse(responseCode = "200", description = "Événement trouvé")
    @ApiResponse(responseCode = "404", description = "Événement non trouvé")
    public Response getEventById(@PathParam("id") Long id) {
        Event event = eventDao.getEventById(id);
        if (event == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new EventDto(event)).build();
    }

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
        eventDao.saveEvent(event);
        return Response.status(Response.Status.CREATED).entity(new EventDto(event)).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Mettre à jour un événement", description = "Met à jour un événement")
    @ApiResponse(responseCode = "200", description = "Événement mis à jour")
    public Response updateEvent(@PathParam("id") Long id, Event event) {
        event.setEventId(id);
        eventDao.updateEvent(event);
        return Response.status(Response.Status.OK).entity(new EventDto(event)).build();
    }

    @PATCH
    @Path("/{id}")
    @Operation(summary = "Mettre à jour partiellement un événement", description = "Met à jour partiellement un événement")
    @ApiResponse(responseCode = "200", description = "Événement mis à jour")
    public Response partialUpdateEvent(@PathParam("id") Long id, Event event) {
        event.setEventId(id);
        eventDao.partialUpdateEvent(event);
        return Response.status(Response.Status.OK).entity(new EventDto(event)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Supprimer un événement", description = "Supprime un événement")
    @ApiResponse(responseCode = "204", description = "Événement supprimé")
    public Response deleteEvent(@PathParam("id") Long id) {
        eventDao.deleteEvent(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }
}
