package soa.jaxrslabs.booktrainwebservicerest;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Simule une base de données en mémoire. Les listes sont statiques car JAX-RS
 * crée une nouvelle instance des ressources à chaque requête.
 */
public class BookTrainBD {

    private static final List<Train> trains = new CopyOnWriteArrayList<>();
    private static final List<BookTrain> bookTrains = new CopyOnWriteArrayList<>();
    private static final AtomicInteger compteur = new AtomicInteger();

    static {
        trains.add(new Train("TR123", "Poitiers", "Paris", 1250));
        trains.add(new Train("TR127", "Poitiers", "Paris", 1420));
        trains.add(new Train("TR129", "Poitiers", "Paris", 1710));
    }

    public static List<Train> getTrains() {
        return trains;
    }

    public static List<BookTrain> getBookTrains() {
        return bookTrains;
    }

    public static String nouveauNumero() {
        return "RES" + compteur.incrementAndGet();
    }

    /** Retourne le train demandé, ou null s'il n'existe pas. */
    public static Train findTrain(String numTrain) {
        for (Train t : trains) {
            if (t.getNumTrain().equals(numTrain)) {
                return t;
            }
        }
        return null;
    }

    /** Retourne la réservation demandée, ou null si elle n'existe pas. */
    public static BookTrain findBookTrain(String bookNumber) {
        for (BookTrain b : bookTrains) {
            if (b.getBookNumber().equals(bookNumber)) {
                return b;
            }
        }
        return null;
    }
}
