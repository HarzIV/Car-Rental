package carrental.backend;

import carrental.backend.json.CarRepository;

public class CarFilter {
    public String category;
    public PriceRange priceRange;
    public DateRange dateRange;
    public String motorType;
    public String transmissionType;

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

    public boolean matches(Car car) {
        return (category == null         || category.equalsIgnoreCase(car.category))
            && (motorType == null        || motorType.equalsIgnoreCase(car.motor))
            && (transmissionType == null || transmissionType.equalsIgnoreCase(car.transmission))
            && (priceRange == null       || (car.pricePerDayInEuro >= priceRange.min() && car.pricePerDayInEuro <= priceRange.max()))
            && (dateRange == null        || CarRepository.isCarAvailable(car, dateRange));
    }

    public static CarFilter getInstance() {
        if (singleton == null) {
            singleton = new CarFilter();
        }

        return singleton;
    }
}
