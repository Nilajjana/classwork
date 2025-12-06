import java.util.Scanner;

class Account {
    // Data members
    private String bankName;
    private String accountID;
    private String accountName;
    private double balance;
    private String password;

    // Member function to input account details
    public void Get_Account_Details() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        bankName = sc.nextLine();

        System.out.print("Enter Account ID: ");
        accountID = sc.nextLine();

        System.out.print("Enter Account Name: ");
        accountName = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();

        System.out.print("Set a 4-digit Password: ");
        password = sc.next();
    }

    // Member function to display account details
    public void Display() {
        System.out.println("\nAccount Details:");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account ID: " + accountID);
        System.out.println("Account Name: " + accountName);
        System.out.println("Balance: " + balance);
    }

    // Member function to validate password
    private boolean Validate_password() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your 4-digit password: ");
        String enteredPassword = sc.next();
        return enteredPassword.equals(password);
    }

    // Member function to withdraw money
    public void With_Draw() {
        if (Validate_password()) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal successful! Remaining balance: " + balance);
            } else {
                System.out.println("Insufficient balance or invalid amount.");
            }
        } else {
            System.out.println("Incorrect password. Transaction denied.");
        }
    }

    // Member function to deposit money
    public void Deposit() {
        if (Validate_password()) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit successful! New balance: " + balance);
            } else {
                System.out.println("Invalid deposit amount.");
            }
        } else {
            System.out.println("Incorrect password. Transaction denied.");
        }
    }
}

public class BankApplication {
    public static void main(String[] args) {
        // Create an object of Account class
        Account account = new Account();

        // Input account details
        account.Get_Account_Details();

        // Display account details
        account.Display();

        Scanner sc = new Scanner(System.in);
        while (true) {
            // Menu for user to perform operations
            System.out.println("\nMenu:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Account Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    account.Deposit();
                    break;
                case 2:
                    account.With_Draw();
                    break;
                case 3:
                    account.Display();
                    break;
                case 4:
                    System.out.println("Thank you for using the banking system!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
