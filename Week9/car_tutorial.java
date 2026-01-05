package Week9;


/**
 * Write a description of class Car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class car_tutorial extends Vehicle_tutorial
{
    private int doors;
    
    public car_tutorial(String brandName, int speed, int doors){
        super(brandName, speed);
        this.doors = doors;
    }
    
    public void displayCarDetails()
    {
        System.out.println("Brand Name: "+ super.brandName);
        System.out.println("Speed : "+ super.speed);
        System.out.println("No of doors: "+ this.doors);
    }
}