package Week9;


/**
 * Write a description of class Scooter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scooter extends Vehicle_tutorial
{
    private boolean hasGears;
    
    public Scooter(String brandName, int speed, boolean hasGears)
    {
        super(brandName, speed);
        this.hasGears = hasGears;
    }
    
    public void displayDetails()
    {
        System.out.println("Brand Name: "+ super.brandName);
        System.out.println("Speed : "+ super.speed);
        System.out.println("Gears: "+ this.hasGears);
        
    }
    
}