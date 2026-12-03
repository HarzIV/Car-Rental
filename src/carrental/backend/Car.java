package carrental.backend;

import com.google.gson.annotations.SerializedName;

/**
 * Car is a data class for a car object.
 */
public class Car {
    public int ageRequirement;
    public String brand;
    public String category;
    public double consumptionPer100km;
    @SerializedName(value = "depositInEuro", alternate = { "deposit" })
    public double depositInEuro;
    public int doors;
    public int forceInHorsePower;
    public int kilometerPerDay;
    public String motor;
    public String name;
    public String numberPlate;
    public double pricePerDayInEuro;
    public int seats;
    public String transmission;
}
