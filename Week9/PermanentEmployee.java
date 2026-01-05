package Week9;


/**
 * Write a description of class PermanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends Employees
{
    private double houseRentAllowance;
    private double dearnessAllowance;
    
    public PermanentEmployee(int employeeId, String name, double basicSalary, double houseRentAllowance, double dearnessAllowance)
    {
        super(employeeId, name, basicSalary);
        this.houseRentAllowance = houseRentAllowance;
        this.dearnessAllowance = dearnessAllowance;
    }
    
    double calculateTotalSalary()
    {
        double total = (super.basicSalary + this.houseRentAllowance + this.dearnessAllowance + super.calculateBonus());
        return total;
    }
    
    void permanentEmployeeDetails()
    {
        System.out.println("House Rent Allowance(HRA): "+this.houseRentAllowance);
        System.out.println("Dearness Allowance(DA): "+this.dearnessAllowance);
        System.out.println("Total Salary: "+calculateTotalSalary());
        
    }
}
