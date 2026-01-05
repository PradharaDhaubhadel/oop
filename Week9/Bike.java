package Week9;


/**
 * Write a description of class Bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bike extends Vehicle
{
    private int engineCapacity;
    
    
    public Bike(int vehicleId, String brand, double BasePrice, int engineCapacity)
    {
        super(vehicleId, brand, BasePrice);
        this.engineCapacity = engineCapacity;
    }
    
    double calculateFinalPrice() 
    {
        double tax = super.calculateTax();
        return (super.BasePrice + tax);
    }
    
    void bikeDetails()
    {
        System.out.println("Engine Capacity: "+this.engineCapacity);
        System.out.println("Tax: "+super.calculateTax());
        System.out.println("Final Price: "+this.calculateFinalPrice());
    }
}
