package Week9;


/**
 * Write a description of class VehicleApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehicleApp
{
    public static void main(String[] args)
    {
        Car c1 = new Car(101,"Toyota",124000d,4,"Petrol");
        Bike b1= new Bike(010,"Honda",10500d,580);
        
        c1.displayVehicleInfo();
        c1.carDetails();
        
        System.out.println("");
        
        b1.displayVehicleInfo();
        b1.bikeDetails();
    }
}