/** Actions that both kinds of tour must provide. */
public interface TourInterface {
    String getTourId();
    String getTourName();
    double getPrice();
    int getDurationHours();
    String getDetails();
}
