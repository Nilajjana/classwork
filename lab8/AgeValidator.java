import java.util.Scanner;


class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class AgeValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Enter your age: ");
            int age = Integer.parseInt(scanner.nextLine());
            validateAge(age);
            System.out.println("Valid age entered: " + age);
        } 
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
        } 
        catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        } 
        finally {
            scanner.close();
        }
    }

    private static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative");
        }
        if (age > 150) {
            throw new InvalidAgeException("Age cannot exceed 150 years");
        }
    }
}