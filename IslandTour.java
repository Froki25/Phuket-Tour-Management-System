/** An island tour adds the number of islands visited. */
public class IslandTour extends Tour {
    private final int islandCount;

    public IslandTour(String tourId, String tourName, double price,
                      int durationHours, int islandCount) {
        super(tourId, tourName, price, durationHours);
        if (islandCount <= 0) {
            throw new IllegalArgumentException("Number of islands must be greater than zero.");
        }
        this.islandCount = islandCount;
    }

    // Unique method of IslandTour.
    public int getIslandCount() {
        return islandCount;
    }

    @Override
    public String getDetails() {
        return String.format("%s | Island Tour | %s | THB %.2f | %d hours | %d islands",
                getTourId(), getTourName(), getPrice(), getDurationHours(), islandCount);
    }
}
