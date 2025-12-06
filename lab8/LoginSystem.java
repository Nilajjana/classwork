import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Custom Exception for Invalid Login
class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}

public class LoginSystem {
    private static Map<String, String> userDatabase = new HashMap<>();

    static {
        // Predefined users (username -> password)
        userDatabase.put("admin", "password123");
        userDatabase.put("user", "userpass");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter username: ");
            String username = scanner.nextLine().trim();
            
            System.out.print("Enter password: ");
            String password = scanner.nextLine().trim();
            
            if (username.isEmpty() || password.isEmpty()) {
                throw new InvalidLoginException("Username and password cannot be empty.");
            }

            if (!userDatabase.containsKey(username) || !userDatabase.get(username).equals(password)) {
                throw new InvalidLoginException("Incorrect username or password.");
            }
            
            System.out.println("Login successful! Welcome, " + username);
        } catch (InvalidLoginException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
