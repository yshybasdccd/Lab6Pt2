
/**
 * This program models a savings account with deposits, withdrawals and interest APR
 * The interest applies only on balances more than 0
 *
 * @author Yurii Shyba
 * @version 1.0
 * @since 10/19/2025
 */
public class BankAccount
{
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;
    
    /**
     * No argument constructor
     * It sets the monthly interest rate to 0.044/12 and all other variables to 0
     */
    public BankAccount()
    {
        balance = 0.0;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = 0.044 / 12.0;
    }
    
    /**
     * Constructor for a BankAccount with whole dollar balance
     * 
     * @param inBalance starting whole dollar balance
     * @param intRate APR rate as a percent
     */
    public BankAccount (int inBalance, double intRate)
    {
        balance = inBalance;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = (intRate / 100.0) / 12.0;
    }
    
    /**
     * Constructor for currency mode
     * 
     * @param inBalance starting balance as double
     * @param intRate APR as a percent
     */
    public BankAccount (double inBalance, double intRate)
    {
        balance = inBalance;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = (intRate / 100.0) / 12.0;
    }
    
    /**
     * Adds a deposit to the account
     * 
     * @param add amount to deposit as a double
     */
    public void makeDeposit (double add)
    {
        if (add > 0)
        {
            balance += add;
            deposit += add;
        }
    }
    
    /**
     * Adds a deposit to the account
     * 
     * @param add amount to deposit as an integer
     */
    public void makeDeposit (int add)
    {
        if (add > 0)
        {
            balance += add;
            deposit += add;
        }
    }
    
    /**
     * Substracts a withdrawal from the account
     * 
     * @param sub amount to withdraw as a double
     */
    public void makeWithdraw (double sub)
    {
        if (sub > 0)
        {
            balance -= sub;
            withdraw += sub;
        }
    }
    
    /**
     * Substracts a withdrawal from the account
     * 
     * @param sub amount to withdraw as an integer
     */
    public void makeWithdraw (int sub)
    {
        if (sub > 0)
        {
            balance -= sub;
            withdraw += sub;
        }
    }
    
    /**
     * Calculates monthly interest.
     * Add the interest to the balance
     */
    public void calcInterest()
    {
        if (balance > 0)
        {
            double monthInterest = balance * monthlyIntRate;
            balance += monthInterest;
            interest += monthInterest;
        }
    }
    
    /**
     * Gets the current balance
     * 
     * @return current balance
     */
    public double getBalance()
    {
        return balance;
    }
    
    /**
     * Gets the total amount deposited
     * 
     * @return total deposits
     */
    public double getDeposit()
    {
        return deposit;
    }
    
    /**
     * Gets the total amount withdrawn
     *
     * @return total withdrawals
     */
    public double getWithdraw() {
        return withdraw;
    }

    /**
     * Gets the total interest
     *
     * @return total interest
     */
    public double getInterest() {
        return interest;
    }
}