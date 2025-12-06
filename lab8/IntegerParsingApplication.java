import java.util.Scanner;

// Integer Parser Class
class IntegerParser {
    public static int parseInteger(String input) throws NumberFormatException {
        return Integer.parseInt(input);
    }
}

// Main Class
public class IntegerParsingApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        String userInput = scanner.nextLine();
        
        try {
            int parsedInteger = IntegerParser.parseInteger(userInput);
            System.out.println("Parsed integer: " + parsedInteger);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter a valid integer.");
        } finally {
            scanner.close();
        }
    }
}