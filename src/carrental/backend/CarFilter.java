package carrental.backend;

import carrental.backend.json.CarRepository;

/**
  * The car filters represented as a singleton class
  */
public class CarFilter {
    public String category;
    public PriceRange priceRange;
    public DateRange dateRange;
    public String motorType;
    public String transmissionType;

    /**
     * Resets all filter attributes
     */
    public void reset() {
        category = null;
        motorType = null;
        transmissionType = null;
        priceRange = null;
        dateRange = null;
    }

    private CarFilter() {
        reset();
    };

    private static CarFilter singleton;

    /**
     * Determines whether a car matches the filters or not
     * @param car The car object
     * @return Returns whether it does or not
     */
    public boolean matches(Car car) {
        return (category == null         || category.equalsIgnoreCase(car.category))
            && (motorType == null        || motorType.equalsIgnoreCase(car.motor))
            && (transmissionType == null || transmissionType.equalsIgnoreCase(car.transmission))
            && (priceRange == null       || (car.pricePerDayInEuro >= priceRange.min() && car.pricePerDayInEuro <= priceRange.max()))
            && (dateRange == null        || CarRepository.isCarAvailable(car, dateRange));
    }

    /**
     * @return Returns the only instance of this class
     */
    public static CarFilter getInstance() {
        if (singleton == null) {
            singleton = new CarFilter();
        }

        return singleton;
    }
}
