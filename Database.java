import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** One shared list for both types of tour. No real database is needed. */
public class Database {
    private static final ArrayList<TourInterface> tours = new ArrayList<>();

    private Database() {
        // This helper class is not meant to be instantiated.
    }

    public static void addTour(TourInterface tour) {
        if (tour == null) {
            throw new IllegalArgumentException("Tour cannot be null.");
        }
        for (TourInterface existing : tours) {
            if (existing.getTourId().equalsIgnoreCase(tour.getTourId())) {
                throw new IllegalArgumentException("That Tour ID already exists.");
            }
        }
        tours.add(tour);
    }

    /** Read-only view of the SAME list, not a second list of tour objects. */
    public static List<TourInterface> getTours() {
        return Collections.unmodifiableList(tours);
    }
}
