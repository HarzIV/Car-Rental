package carrental.backend;

public class CarFilter {
    public String category;
    public PriceRange priceRange;
    public DateRange dateRange;
    public String motorType;
    public String transmissionType;

    public void reset() {
        category = "";
        motorType = "";
        transmissionType = "";
        priceRange = null;
        dateRange = null;
    }

    private CarFilter() {
        reset();
    };

    private static CarFilter singleton;

    public static CarFilter getInstance() {
        if (singleton == null) {
            singleton = new CarFilter();
        }

        return singleton;
    }
}
