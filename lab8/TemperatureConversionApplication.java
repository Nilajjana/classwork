import java.util.Scanner;

// Custom Exception Class
class InvalidTemperatureException extends Exception {
    public InvalidTemperatureException(String message) {
        super(message);
    }
}

// Temperature Converter Class
class TemperatureConverter {
    public static double toCelsius(double fahrenheit) throws InvalidTemperatureException {
        if (fahrenheit < -459.67) {
            throw new InvalidTemperatureException("Temperature below absolute zero (-459.67°F) is not possible.");
        }
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double toFahrenheit(double celsius) throws InvalidTemperatureException {
        if (celsius < -273.15) {
            throw new InvalidTemperatureException("Temperature below absolute zero (-273.15°C) is not possible.");
        }
        return (celsius * 9 / 5) + 32;
    }
}

// Main Class
public class TemperatureConversionApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Enter temperature value: ");
            double temperature = scanner.nextDouble();
            
            System.out.print("Convert to (C/F): ");
            char unit = scanner.next().toUpperCase().charAt(0);
            
            if (unit == 'C') {
                double celsius = TemperatureConverter.toCelsius(temperature);
                System.out.println("Converted Temperature: " + celsius + "°C");
            } else if (unit == 'F') {
                double fahrenheit = TemperatureConverter.toFahrenheit(temperature);
                System.out.println("Converted Temperature: " + fahrenheit + "°F");
            } else {
                System.out.println("Error: Invalid conversion unit. Use 'C' for Celsius or 'F' for Fahrenheit.");
            }
        } catch (InvalidTemperatureException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter a valid numeric temperature.");
        } finally {
            scanner.close();
        }
    }
}