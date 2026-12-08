package carrental.backend;

/**
 * A record containing two doubles.
 */ 
public record PriceRange(double min, double max) {
    @Override
    public final String toString() {
        return String.format("%.2f€ bis %.2f€", min(), max());
    }

}