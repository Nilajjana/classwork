import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception Class for Division by Zero
class DivisionByZeroException extends Exception {
    public DivisionByZeroException(String message) {
        super(message);
    }
}

public class IntegerDivision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        
        try {
            System.out.print("Enter the number of elements: ");
            int n = scanner.nextInt();
            
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                numbers.add(scanner.nextInt());
            }
            
            System.out.print("Enter the divisor: ");
            int divisor = scanner.nextInt();
            
            if (divisor == 0) {
                throw new DivisionByZeroException("Cannot divide by zero.");
            }
            
            System.out.println("Results:");
            for (int num : numbers) {
                System.out.println(num + " / " + divisor + " = " + (num / divisor));
            }
            
        } catch (DivisionByZeroException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter only integers.");
        } finally {
            scanner.close();
        }
    }
}