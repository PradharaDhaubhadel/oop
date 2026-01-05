package Week9;


/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{
    public static void main(String[] args){
        SavingAccount a1 = new SavingAccount(111101,"Abc",54000d,7);
        CurrentAccount a2 = new CurrentAccount(111102,"Xyz",32000d,10000d);
        
        a1.deposit(73000d);
        a2.withdraw(25000d);
        
        System.out.println("For Saving Account");
        a1.savingAccDetails();
        System.out.println("Balance: "+a1.getBalance());
        
        System.out.println("For Current Account");
        a2.currentAccDetails();
        System.out.println("Balance: "+a2.getBalance());
    }
}