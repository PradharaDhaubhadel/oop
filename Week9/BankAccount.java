package Week9;


/**
 * Write a description of class BankAcount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    protected int accountNumber;
    protected String accountholderName;
    protected double balance;
    
    public BankAccount(int accountNumber, String accountholderName, double balance)
    {
        this.accountNumber = accountNumber;
        this.accountholderName = accountholderName;
        this.balance = balance;
    }
    
    void deposit(double amount)
    {
        this.balance += amount;
    }
    
    double getBalance()
    {
        return this.balance;
    }

}