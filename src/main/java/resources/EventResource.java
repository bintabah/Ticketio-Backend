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
@Tag(name = "Events", description = "API to manage events")
public class EventResource {

    private EventDao eventDao = new EventDao();

    @GET
    @Path("/{id}")
    @Operation(summary = "Get an event by ID", description = "Returns a specific event")
    @ApiResponse(responseCode = "200", description = "Event found")
    @ApiResponse(responseCode = "404", description = "Event not found")
    public Response getEventById(@PathParam("id") Long id) {
        Event event = eventDao.getEventById(id);
        if (event == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(new EventDto(event)).build();
    }

    @GET
    @Operation(summary = "Get all events", description = "Returns all events")
    @ApiResponse(responseCode = "200", description = "Success")
    public List<EventDto> getAllEvents() {
        return eventDao.getAllEvents()
                       .stream()
                       .map(EventDto::new)
                       .collect(Collectors.toList());
    }

    @POST
    @Operation(summary = "Create an event", description = "Create a new event")
    @ApiResponse(responseCode = "201", description = "Event created")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response createEvent(Event event) {
        try {
            if (event == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                             .entity("Invalid input: Event must not be null")
                             .build();
            }
            eventDao.saveEvent(event);
            return Response.status(Response.Status.CREATED).entity(new EventDto(event)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error creating event: " + e.getMessage())
                         .build();
        }
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update an event", description = "Update an event")
    @ApiResponse(responseCode = "200", description = "Event updated")
    @ApiResponse(responseCode = "404", description = "Event not found")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response updateEvent(@PathParam("id") Long id, Event event) {
        try {
            if (id == null || event == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                             .entity("Invalid input: ID and event must not be null")
                             .build();
            }

            event.setEventId(id);
            Event updatedEvent = eventDao.updateEvent(event);
            if (updatedEvent == null) {
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("Event with ID " + id + " not found")
                             .build();
            }
            return Response.ok(new EventDto(updatedEvent)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error updating event: " + e.getMessage())
                         .build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete an event", description = "Delete an event")
    @ApiResponse(responseCode = "204", description = "Event deleted")
    @ApiResponse(responseCode = "404", description = "Event not found")
    @ApiResponse(responseCode = "500", description = "Server error")
    public Response deleteEvent(@PathParam("id") Long id) {
        try {
            Event event = eventDao.getEventById(id);
            if (event == null) {
                return Response.status(Response.Status.NOT_FOUND)
                             .entity("Event with ID " + id + " not found")
                             .build();
            }
            eventDao.deleteEvent(id);
            return Response.status(Response.Status.NO_CONTENT).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                         .entity("Error deleting event: " + e.getMessage())
                         .build();
        }
    }
}
