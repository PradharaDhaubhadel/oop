package Week9;


/**
 * Write a description of class ContractEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ContractEmployee extends Employees
{
    private int workingDays;
    
    public ContractEmployee(int employeeId, String name, double basicSalary, int workingDays)
    {
        super(employeeId, name, basicSalary);
        this.workingDays = workingDays;
    }
    
    double calculateTotalSalary()
    {
        double salary = (super.basicSalary * this.workingDays);
        return salary;
    }
    
    void contractEmployeeDetails()
    {
        System.out.println("Working Days: "+this.workingDays);
        System.out.println("Total salary: "+calculateTotalSalary());
    }
}