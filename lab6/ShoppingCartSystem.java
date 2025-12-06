
abstract class Product 
{
    public abstract double calculatePrice();
    public abstract String getDetails();
}
class Electronics extends Product 
{
    private String brand;
    private double price;
    private double discount;
    public Electronics(String brand, double price, double discount) 
    {
        this.brand = brand;
        this.price = price;
        this.discount = discount;
    }
    @Override
    public double calculatePrice() 
    {
        return price - (price * discount / 100);
    }
    @Override
    public String getDetails() {
        return "Electronics [Brand=" + brand + ", Price=" + price + ", Discount=" + discount + "%]";
    }
}
class Clothing extends Product 
{
    private String type;
    private double price;
    private boolean isOnSale;
    public Clothing(String type, double price, boolean isOnSale) 
    {
        this.type = type;
        this.price = price;
        this.isOnSale = isOnSale;
    }
    @Override
    public double calculatePrice() 
    {
        if (isOnSale) {
            return price * 0.8; 
        } else {
            return price;
        }
    }

    @Override
    public String getDetails() {
        return "Clothing [Type=" + type + ", Price=" + price + ", On Sale=" + isOnSale + "]";
    }
}

// Groceries subclass
class Groceries extends Product {
    private String name;
    private double price;
    private int quantity;

    public Groceries(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public double calculatePrice() {
        // Groceries may offer bulk discounts
        if (quantity > 10) {
            return price * quantity * 0.9; // 10% off for bulk purchase
        } else {
            return price * quantity;
        }
    }

    @Override
    public String getDetails() {
        return "Groceries [Name=" + name + ", Price=" + price + ", Quantity=" + quantity + "]";
    }
}

// ShoppingCart class to manage products
class ShoppingCart {
    private Product[] products;
    private int productCount;

    public ShoppingCart(int size) {
        products = new Product[size];
        productCount = 0;
    }

    public void addProduct(Product product) {
        if (productCount < products.length) {
            products[productCount++] = product;
        } else {
            System.out.println("Shopping cart is full.");
        }
    }

    public double calculateTotalPrice() {
        double total = 0;
        for (int i = 0; i < productCount; i++) {
            total += products[i].calculatePrice();
        }
        return total;
    }

    public void displayCartDetails() {
        for (int i = 0; i < productCount; i++) {
            System.out.println(products[i].getDetails());
        }
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        // Create product objects
        Electronics laptop = new Electronics("HP", 50000, 10); // 10% discount
        Clothing tshirt = new Clothing("T-Shirt", 1000, true); // On Sale
        Groceries apples = new Groceries("Apples", 50, 15); // Bulk purchase

        // Create shopping cart and add products
        ShoppingCart cart = new ShoppingCart(5);
        cart.addProduct(laptop);
        cart.addProduct(tshirt);
        cart.addProduct(apples);

        // Display cart details
        System.out.println("Shopping Cart Details:");
        cart.displayCartDetails();

        // Calculate total price dynamically
        double total = cart.calculateTotalPrice();
        System.out.println("\nTotal Price: " + total);
    }
}
