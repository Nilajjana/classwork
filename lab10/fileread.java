import java.io.DataInputStream;
import java.io.IOException;

public class DataInputStreamExample {
    public static void main(String[] args) {
        try (DataInputStream dis = new DataInputStream(System.in)) 
        {
            System.out.print("Enter an integer: ");
            int intValue = Integer.parseInt(dis.readLine());

            System.out.print("Enter a float: ");
            float floatValue = Float.parseFloat(dis.readLine());

            System.out.print("Enter a double: ");
            double doubleValue = Double.parseDouble(dis.readLine());

            System.out.println("You entered:");
            System.out.println("Integer: " + intValue);
            System.out.println("Float: " + floatValue);
            System.out.println("Double: " + doubleValue);
        } 
        catch (IOException | NumberFormatException e) 
        {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
}