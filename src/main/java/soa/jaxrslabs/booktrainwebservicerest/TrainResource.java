package soa.jaxrslabs.booktrainwebservicerest;

import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

@Path("/trains")
@Produces(MediaType.APPLICATION_XML)
public class TrainResource {

    /** GET /trains : tous les trains. */
    @GET
    public Response getTrains() {
        return reponseListe(BookTrainBD.getTrains());
    }

    /** GET /trains/numTrain-TR123 : un train. */
    @GET
    @Path("numTrain-{id}")
    public Response getTrain(@PathParam("id") String numTrain) {
        Train train = BookTrainBD.findTrain(numTrain);
        if (train == null) {
            return Response.status(Status.NOT_FOUND)
                    .type(MediaType.TEXT_PLAIN)
                    .entity("Train introuvable : " + numTrain)
                    .build();
        }
        return Response.ok(train).build();
    }

    /**
     * GET /trains/search?departure=..&arrival=..&arrivalhour=..
     * Chaque critère est facultatif. Le paramètre arrivalhour garde le nom de
     * l'énoncé, mais il filtre l'heure de départ : trains partant à cette
     * heure ou plus tard.
     */
    @GET
    @Path("search")
    public Response searchTrainsByCriteria(@QueryParam("departure") String departure,
            @QueryParam("arrival") String arrival,
            @QueryParam("arrivalhour") String arrivalHour) {
        int heureMin = 0;
        if (arrivalHour != null && !arrivalHour.isEmpty()) {
            try {
                heureMin = Integer.parseInt(arrivalHour);
            } catch (NumberFormatException e) {
                return Response.status(Status.BAD_REQUEST)
                        .type(MediaType.TEXT_PLAIN)
                        .entity("arrivalhour doit etre un entier, par exemple 1250")
                        .build();
            }
        }
        List<Train> resultat = new ArrayList<>();
        for (Train t : BookTrainBD.getTrains()) {
            if (correspond(departure, t.getVilleDepart())
                    && correspond(arrival, t.getVilleArrivee())
                    && t.getHeureDepart() >= heureMin) {
                resultat.add(t);
            }
        }
        return reponseListe(resultat);
    }

    /**
     * Sub-resource locator : pas de @GET ni de @POST, la suite de l'URL
     * /trains/booktrains est traitée par BookTrainResource.
     */
    @Path("booktrains")
    public BookTrainResource getBookTrainResource() {
        return new BookTrainResource();
    }

    private static boolean correspond(String critere, String valeur) {
        return critere == null || critere.isEmpty() || critere.equalsIgnoreCase(valeur);
    }

    /** GenericEntity conserve le type List<Train>, nécessaire à JAXB. */
    private static Response reponseListe(List<Train> trains) {
        return Response.ok(new GenericEntity<List<Train>>(trains) { }).build();
    }
}
