interface Taxable {
    double TAX_RATE = 0.1;
    double calculatePriceAfterTax();
}
class Product implements Taxable 
{
    private String name;
    private double price;
    public Product(String name, double price) 
    {
        this.name = name;
        this.price = price;
    }

    // Implement the method from Taxable interface
    @Override
    public double calculatePriceAfterTax() {
        return price + (price * TAX_RATE); // Applying tax
    }

    // Display product details
    public void displayProduct() {
        System.out.println("Product: " + name);
        System.out.println("Base Price: $" + price);
        System.out.println("Price After Tax: $" + calculatePriceAfterTax());
    }
}

// Demonstration of interface constants
public class TaxableDemo {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 1000);
        laptop.displayProduct();  // Output tax calculation
    }
}
