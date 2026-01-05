package Week9;


/**
 * Write a description of class Car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Car extends Vehicle
{
    private int numberOfDoors;
    private String fuelType;
    
    public Car(int vehicleId, String brand, double BasePrice,int numberOfDoors, String fuelType)
    {
        super(vehicleId, brand, BasePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }
    
    double calculateFinalPrice() 
    {
        double tax = calculateTax();
        double luxuryCharge = super.BasePrice * 0.50;
        return (super.BasePrice + tax + luxuryCharge);
    }
    
    void carDetails()
    {
        System.out.println("Number of Doors: "+this.numberOfDoors);
        System.out.println("Fuel Type: "+this.fuelType);
        System.out.println("Tax: "+super.calculateTax());
        System.out.println("Final Price: "+this.calculateFinalPrice());
        
    }
}