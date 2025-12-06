import java.util.Scanner;

public class ATM {
    // Custom exceptions
    public static class InvalidPINException extends Exception {
        public InvalidPINException() { super("Invalid PIN"); }
    }
    
    public static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException() { super("Insufficient balance"); }
    }
    
    public static class InvalidAmountException extends Exception {
        public InvalidAmountException() { super("Invalid withdrawal amount"); }
    }

    private static final String CORRECT_PIN = "1234";
    private static double balance = 1000.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Enter PIN: ");
            String enteredPIN = scanner.nextLine();
            validatePIN(enteredPIN);
            
            System.out.print("Enter withdrawal amount: ");
            double amount = Double.parseDouble(scanner.nextLine());
            withdraw(amount);
            
            System.out.printf("Withdrawal successful. New balance: $%.2f%n", balance);
        } 
        catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format");
        }
        catch (InvalidPINException | InsufficientBalanceException | InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            scanner.close();
        }
    }

    private static void validatePIN(String pin) throws InvalidPINException {
        if (!pin.equals(CORRECT_PIN)) {
            throw new InvalidPINException();
        }
    }

    private static void withdraw(double amount) 
            throws InsufficientBalanceException, InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException();
        }
        if (amount % 20 != 0) {
            throw new InvalidAmountException();
        }
        if (amount > balance) {
            throw new InsufficientBalanceException();
        }
        balance -= amount;
    }
}