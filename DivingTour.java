/** A diving tour adds the planned maximum dive depth. */
public class DivingTour extends Tour {
    private final double maxDepthMeters;

    public DivingTour(String tourId, String tourName, double price,
                      int durationHours, double maxDepthMeters) {
        super(tourId, tourName, price, durationHours);
        if (Double.isNaN(maxDepthMeters) || Double.isInfinite(maxDepthMeters)
                || maxDepthMeters <= 0) {
            throw new IllegalArgumentException("Dive depth must be a positive number.");
        }
        this.maxDepthMeters = maxDepthMeters;
    }

    // Unique method of DivingTour.
    public double getMaxDepthMeters() {
        return maxDepthMeters;
    }

    @Override
    public String getDetails() {
        return String.format("%s | Diving Tour | %s | THB %.2f | %d hours | %.1f m depth",
                getTourId(), getTourName(), getPrice(), getDurationHours(), maxDepthMeters);
    }
}
