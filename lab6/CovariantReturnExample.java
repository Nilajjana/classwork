class Account 
{
    public Account getAccountDetails() 
    {
        System.out.println("Returning a generic Account object.");
        return this; 
    }
}
class SavingsAccount extends Account 
{
    @Override
    public SavingsAccount getAccountDetails() 
    { 
        System.out.println("Returning a SavingsAccount object.");
        return this;
    }
    public void calculateInterest() 
    {
        System.out.println("Calculating interest for SavingsAccount...");
    }
}

// Subclass for CurrentAccount
class CurrentAccount extends Account {
    @Override
    public CurrentAccount getAccountDetails() { // Covariant return type
        System.out.println("Returning a CurrentAccount object.");
        return this; // Returns the current CurrentAccount object
    }

    public void provideOverdraftFacility() {
        System.out.println("Providing overdraft facility for CurrentAccount...");
    }
}
public class CovariantReturnExample 
{
    public static void main(String[] args) 
    {
        Account account1 = new SavingsAccount();
        Account account2 = new CurrentAccount();
        SavingsAccount savings = (SavingsAccount) account1.getAccountDetails();
        savings.calculateInterest();
        CurrentAccount current = (CurrentAccount) account2.getAccountDetails();
        current.provideOverdraftFacility();
    }
}
