import java.util.Scanner;
import java.util.regex.Pattern;

// Custom Exception Classes
class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

class InvalidPhoneNumberException extends Exception {
    public InvalidPhoneNumberException(String message) {
        super(message);
    }
}

class MissingFieldException extends Exception {
    public MissingFieldException(String message) {
        super(message);
    }
}

// Registration System Class
class RegistrationSystem {
    public void registerUser(String name, String email, String phoneNumber) throws MissingFieldException, InvalidEmailException, InvalidPhoneNumberException {
        if (name == null || name.trim().isEmpty()) {
            throw new MissingFieldException("Name field is missing.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new MissingFieldException("Email field is missing.");
        }
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new MissingFieldException("Phone number field is missing.");
        }

        if (!Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email)) {
            throw new InvalidEmailException("Invalid email format.");
        }
        
        if (!Pattern.matches("^\\d{10}$", phoneNumber)) {
            throw new InvalidPhoneNumberException("Invalid phone number format. It should contain exactly 10 digits.");
        }
        
        System.out.println("Registration successful for: " + name);
    }
}

// Main Class
public class UserRegistration {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phoneNumber = scanner.nextLine();

        RegistrationSystem regSys = new RegistrationSystem();
        
        try {
            regSys.registerUser(name, email, phoneNumber);
        } catch (MissingFieldException | InvalidEmailException | InvalidPhoneNumberException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}