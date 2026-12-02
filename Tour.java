public abstract class Tour implements TourInterface {
    private final String tourId;
    private final String tourName;
    private final double price;
    private final int durationHours;

    protected Tour(String tourId, String tourName, double price, int durationHours) {
        if (tourId == null || tourId.trim().isEmpty()) {
            throw new IllegalArgumentException("Tour ID cannot be empty.");
        }
        if (tourName == null || tourName.trim().isEmpty()) {
            throw new IllegalArgumentException("Tour name cannot be empty.");
        }
        if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be a positive number.");
        }
        if (durationHours <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }
        this.tourId = tourId.trim();
        this.tourName = tourName.trim();
        this.price = price;
        this.durationHours = durationHours;
    }

    // This is an interface method. 'final' stops subclasses from changing it.
    @Override
    public final String getTourId() {
        return tourId;
    }

    @Override
    public String getTourName() {
        return tourName;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int getDurationHours() {
        return durationHours;
    }

    // Each kind of tour must supply its own description.
    @Override
    public abstract String getDetails();
}
