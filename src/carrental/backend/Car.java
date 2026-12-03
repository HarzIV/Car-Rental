package carrental.backend;

import com.google.gson.annotations.SerializedName;

public class Car {
    public int ageRequirement = 21;
    public String brand = "BMW";
    public String category = "SUV";
    public double consumptionPer100km = 6.5;
    @SerializedName(value = "depositInEuro", alternate = { "deposit" })
    public double depositInEuro = 500.00;
    public int doors = 4;
    public int forceInHorsePower = 550;
    public int kilometerPerDay = 200;
    public String motor = "Diesel";
    public String name = "BMW 3er";
    public String numberPlate = "GS-FN-67";
    public double pricePerDayInEuro = 100.00;
    public int seats = 5;
    public String transmission = "automatic";
}
