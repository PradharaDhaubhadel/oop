package Week9;


/**
 * Write a description of class Payroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Payroll
{
    public static void main(String[] args)
    {
        PermanentEmployee e1 = new PermanentEmployee(103,"Xyz Abc",43000d,7000d,3000d);
        ContractEmployee e2 = new ContractEmployee(107,"Abc Xyz",25000d,43);
        
        e1.displayEmployee();
        e1.permanentEmployeeDetails();
        
        e2.displayEmployee();
        e2.contractEmployeeDetails();
        
    }
}