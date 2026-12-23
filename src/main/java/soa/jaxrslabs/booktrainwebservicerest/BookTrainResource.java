package soa.jaxrslabs.booktrainwebservicerest;

import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

/** CRUD des réservations, accessible via TrainResource (/trains/booktrains). */
@Produces(MediaType.APPLICATION_XML)
public class BookTrainResource {

    /** POST /trains/booktrains, formulaire : numTrain, numberPlaces. */
    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response createBookTrain(@FormParam("numTrain") String numTrain,
            @FormParam("numberPlaces") int numberPlaces) {
        Train train = BookTrainBD.findTrain(numTrain);
        if (train == null) {
            return erreur(Status.NOT_FOUND, "Train introuvable : " + numTrain);
        }
        if (numberPlaces < 1) {
            return erreur(Status.BAD_REQUEST, "numberPlaces doit etre superieur a 0");
        }
        BookTrain reservation = new BookTrain();
        reservation.setBookNumber(BookTrainBD.nouveauNumero());
        reservation.setCurrentTrain(train);
        reservation.setNumberPlaces(numberPlaces);
        BookTrainBD.getBookTrains().add(reservation);
        return Response.status(Status.CREATED).entity(reservation).build();
    }

    /** GET /trains/booktrains : toutes les réservations. */
    @GET
    public Response getBookTrains() {
        return Response.ok(
                new GenericEntity<List<BookTrain>>(BookTrainBD.getBookTrains()) { }).build();
    }

    /** GET /trains/booktrains/{id} : une réservation. */
    @GET
    @Path("{id}")
    public Response getBookTrain(@PathParam("id") String bookNumber) {
        BookTrain reservation = BookTrainBD.findBookTrain(bookNumber);
        if (reservation == null) {
            return erreur(Status.NOT_FOUND, "Reservation introuvable : " + bookNumber);
        }
        return Response.ok(reservation).build();
    }

    /** PUT /trains/booktrains/{id}, formulaire : numberPlaces. */
    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response updateBookTrain(@PathParam("id") String bookNumber,
            @FormParam("numberPlaces") int numberPlaces) {
        BookTrain reservation = BookTrainBD.findBookTrain(bookNumber);
        if (reservation == null) {
            return erreur(Status.NOT_FOUND, "Reservation introuvable : " + bookNumber);
        }
        if (numberPlaces < 1) {
            return erreur(Status.BAD_REQUEST, "numberPlaces doit etre superieur a 0");
        }
        reservation.setNumberPlaces(numberPlaces);
        return Response.ok(reservation).build();
    }

    /** DELETE /trains/booktrains/{id}. */
    @DELETE
    @Path("{id}")
    public Response removeBookTrain(@PathParam("id") String bookNumber) {
        BookTrain reservation = BookTrainBD.findBookTrain(bookNumber);
        if (reservation == null) {
            return erreur(Status.NOT_FOUND, "Reservation introuvable : " + bookNumber);
        }
        BookTrainBD.getBookTrains().remove(reservation);
        return Response.status(Status.NO_CONTENT).build();
    }

    private static Response erreur(Status statut, String message) {
        return Response.status(statut).type(MediaType.TEXT_PLAIN).entity(message).build();
    }
}
