package Week9;


/**
 * Write a description of class Vehicle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Vehicle
{
    protected int vehicleId;
    protected String brand;
    protected double BasePrice;
    
    public Vehicle(int vehicleId, String brand, double basePrice)
    {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.BasePrice = basePrice;
    }
    
    void displayVehicleInfo()
    {
        System.out.println("Vehicle ID: "+this.vehicleId);
        System.out.println("Brand: "+this.brand);
        System.out.println("Base Price: NRs."+this.BasePrice);
    }
    
    double calculateTax()
    {
        return this.BasePrice * 0.10;
    }
}