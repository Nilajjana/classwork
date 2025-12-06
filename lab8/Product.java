import java.util.HashMap;
import java.util.Map;

public class Product {
    private String id;
    private String name;
    private double price;
    private static final Map<String, Product> inventory = new HashMap<>();

    // Custom Exceptions
    public static class NegativePriceException extends Exception {
        public NegativePriceException(String message) { super(message); }
    }
    
    public static class InvalidProductIdException extends Exception {
        public InvalidProductIdException(String message) { super(message); }
    }
    
    public static class MissingInformationException extends Exception {
        public MissingInformationException(String message) { super(message); }
    }

    private Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Add product with validation
    public static void addProduct(String id, String name, double price) 
            throws MissingInformationException, NegativePriceException {
        if (id == null || id.isBlank() || name == null || name.isBlank()) {
            throw new MissingInformationException("Missing product information (ID and name required)");
        }
        if (price < 0) {
            throw new NegativePriceException("Negative price not allowed: " + price);
        }
        inventory.put(id, new Product(id, name, price));
    }

    // Remove product with validation
    public static void removeProduct(String id) throws InvalidProductIdException {
        if (!inventory.containsKey(id)) {
            throw new InvalidProductIdException("Product ID not found: " + id);
        }
        inventory.remove(id);
    }

    // Update price with validation
    public static void updatePrice(String id, double newPrice) 
            throws InvalidProductIdException, NegativePriceException {
        if (!inventory.containsKey(id)) {
            throw new InvalidProductIdException("Product ID not found: " + id);
        }
        if (newPrice < 0) {
            throw new NegativePriceException("Negative price not allowed: " + newPrice);
        }
        inventory.get(id).price = newPrice;
    }

    // Demonstration
    public static void main(String[] args) {
        try {
            // Valid operations
            addProduct("P100", "Wireless Mouse", 29.99);
            addProduct("P200", "Mechanical Keyboard", 89.99);
            updatePrice("P100", 24.99);
            removeProduct("P200");
            
            // Test exceptions
            addProduct("", "Test Product", 9.99); // Missing ID
        } catch (MissingInformationException | NegativePriceException | InvalidProductIdException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            updatePrice("P300", 19.99); // Invalid ID
        } catch (InvalidProductIdException | NegativePriceException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            addProduct("P400", null, -10.00); // Missing name and negative price
        } catch (MissingInformationException | NegativePriceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}