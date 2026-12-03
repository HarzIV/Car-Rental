package carrental.backend;

import com.google.gson.JsonObject;

/**
 * Car is a data class for a car object.
 */
public class Car {
    public int ageRequirement;
    public String brand;
    public String category;
    public double consumptionPer100km;
    public double deposit;
    public int doors;
    public int forceInHorsePower;
    public int kilometerPerDay;
    public String motor;
    public String name;
    public String numberPlate;
    public double pricePerDayInEuro;
    public int seats;
    public String transmission;

    public Car(JsonObject carAttributes) {
        this.ageRequirement = carAttributes.get("ageRequirement").getAsInt();
        this.brand = carAttributes.get("brand").getAsString();
        this.category = carAttributes.get("category").getAsString();
        this.consumptionPer100km = carAttributes.get("consumptionPer100km").getAsDouble();
        this.deposit = carAttributes.get("deposit").getAsDouble();
        this.doors = carAttributes.get("doors").getAsInt();
        this.forceInHorsePower = carAttributes.get("forceInHorsePower").getAsInt();
        this.kilometerPerDay = carAttributes.get("kilometerPerDay").getAsInt();
        this.motor = carAttributes.get("motor").getAsString();
        this.name = carAttributes.get("name").getAsString();
        this.numberPlate = carAttributes.get("numberPlate").getAsString();
        this.pricePerDayInEuro = carAttributes.get("pricePerDayInEuro").getAsDouble();
        this.seats = carAttributes.get("seats").getAsInt();
        this.transmission = carAttributes.get("transmission").getAsString();
    }
}
