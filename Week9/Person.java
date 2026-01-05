package Week9;


/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    protected int id;
    protected String name;
    protected double basicSalary;
    static String collegeName;
    
    public Person(int id, String name, double basicSalary)
    {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
         
    }
    
    double calculateAnnualSalary()
    {
        double annual = this.basicSalary * 12;
        return annual;
    }
}
