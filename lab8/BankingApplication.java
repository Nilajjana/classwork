import java.util.HashMap;
import java.util.Scanner;


class InsufficientFundsException extends Exception 
{
    public InsufficientFundsException(String message) 
    {
        super(message);
    }
}

class InvalidAccountException extends Exception 
{
    public InvalidAccountException(String message) 
    {
        super(message);
    }
}

class InvalidTransactionAmountException extends Exception 
{
    public InvalidTransactionAmountException(String message) 
    {
        super(message);
    }
}


class BankAccount 
{
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) 
    {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) throws InvalidTransactionAmountException {
        if (amount <= 0) {
            throw new InvalidTransactionAmountException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        System.out.println("Deposit successful. New balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException, InvalidTransactionAmountException {
        if (amount <= 0) {
            throw new InvalidTransactionAmountException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }
}

// Bank System Class
class BankSystem {
    private HashMap<String, BankAccount> accounts = new HashMap<>();

    public void addAccount(String accountNumber, double balance) {
        accounts.put(accountNumber, new BankAccount(accountNumber, balance));
    }

    public BankAccount getAccount(String accountNumber) throws InvalidAccountException {
        if (!accounts.containsKey(accountNumber)) {
            throw new InvalidAccountException("Invalid account number: " + accountNumber);
        }
        return accounts.get(accountNumber);
    }
}

// Main Class
public class BankingApplication {
    public static void main(String[] args) {
        BankSystem bankSystem = new BankSystem();
        bankSystem.addAccount("12345", 5000);
        bankSystem.addAccount("67890", 3000);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        try {
            BankAccount account = bankSystem.getAccount(accountNumber);
            System.out.print("Enter transaction type (deposit/withdraw): ");
            String transactionType = scanner.nextLine();

            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();

            if (transactionType.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (transactionType.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            } else {
                System.out.println("Invalid transaction type.");
            }
        } catch (InvalidAccountException | InsufficientFundsException | InvalidTransactionAmountException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}