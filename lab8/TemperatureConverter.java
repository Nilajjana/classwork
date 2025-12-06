import java.util.Scanner;

// Custom Exception for Invalid Temperature Input
class InvalidTemperatureException extends Exception {
    public InvalidTemperatureException(String message) {
        super(message);
    }
}

public class TemperatureConverter {
    public static double toCelsius(double fahrenheit) throws InvalidTemperatureException {
        if (fahrenheit < -459.67) {
            throw new InvalidTemperatureException("Temperature below absolute zero is not possible.");
        }
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double toFahrenheit(double celsius) throws InvalidTemperatureException {
        if (celsius < -273.15) {
            throw new InvalidTemperatureException("Temperature below absolute zero is not possible.");
        }
        return (celsius * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Enter temperature: ");
            double temperature = scanner.nextDouble();
            
            System.out.print("Convert to (C/F): ");
            char scale = scanner.next().toUpperCase().charAt(0);
            
            double convertedTemp;
            if (scale == 'C') {
                convertedTemp = toCelsius(temperature);
                System.out.println("Converted Temperature: " + convertedTemp + " °C");
            } else if (scale == 'F') {
                convertedTemp = toFahrenheit(temperature);
                System.out.println("Converted Temperature: " + convertedTemp + " °F");
            } else {
                throw new IllegalArgumentException("Invalid scale. Use 'C' for Celsius or 'F' for Fahrenheit.");
            }
        } catch (InvalidTemperatureException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a numeric temperature and a valid scale.");
        } finally {
            scanner.close();
        }
    }
}
