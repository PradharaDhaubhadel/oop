package Week9;


/**
 * Write a description of class Employees here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employees
{
    protected int employeeId;
    protected String name;
    protected double basicSalary;
    
    public Employees(int employeeId, String name, double basicSalary)
    {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    
    double calculateBonus()
    {
        double bonus = this.basicSalary * 0.10;
        return bonus;
    }
    
    void displayEmployee()
    {
        System.out.println("Employee ID: "+this.employeeId);
        System.out.println("Name: "+this.name);
        System.out.println("Salary: "+this.basicSalary);
    }
}