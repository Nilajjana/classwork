import java.util.ArrayList;
import java.util.Scanner;
class Account 
{
    protected double balance;
    public Account(double balance) 
    {
        this.balance = balance;
    }
    public void calculateInterest() 
    {
        System.out.println("Interest calculation for generic account is not defined.");
    }
}
class SavingsAccount extends Account 
{
    private static final double INTEREST_RATE = 0.04;
    public SavingsAccount(double balance) 
    {
        super(balance);
    }
    @Override
    public void calculateInterest() 
    {
        double interest = balance * INTEREST_RATE;
        System.out.println("Savings Account Interest: " + interest);
    }
}
class FixedDepositAccount extends Account 
{
    private static final double INTEREST_RATE = 0.06; 
    public FixedDepositAccount(double balance) 
    {
        super(balance);
    }
    @Override
    public void calculateInterest() 
    {
        double interest = balance * INTEREST_RATE;
        System.out.println("Fixed Deposit Account Interest: " + interest);
    }
}
public class BankingSystem 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();
        System.out.println("Dynamic Banking System");
        while (true) 
        {
            System.out.println("\n1. Add Savings Account");
            System.out.println("2. Add Fixed Deposit Account");
            System.out.println("3. Calculate Interest for All Accounts");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            switch (choice) 
            {
                case 1:
                    System.out.print("Enter balance for Savings Account: ");
                    double savingsBalance = scanner.nextDouble();
                    accounts.add(new SavingsAccount(savingsBalance));
                    System.out.println("Savings Account added.");
                    break;
                case 2:
                    System.out.print("Enter balance for Fixed Deposit Account: ");
                    double fixedDepositBalance = scanner.nextDouble();
                    accounts.add(new FixedDepositAccount(fixedDepositBalance));
                    System.out.println("Fixed Deposit Account added.");
                    break;
                case 3:
                    System.out.println("\nCalculating Interest for All Accounts:");
                    for (Account account : accounts) 
                    {
                        account.calculateInterest();
                    }
                    break;
                case 4:
                    System.out.println("Exiting system. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
