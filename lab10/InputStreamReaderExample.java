import java.io.IOException;
import java.io.InputStreamReader;

public class InputStreamReaderExample {
    public static void main(String[] args) {
        System.out.println("Enter a line of text:");

        try (InputStreamReader isr = new InputStreamReader(System.in)) {
            StringBuilder input = new StringBuilder();
            int character;
            
            while ((character = isr.read()) != '\n') { // Read until Enter is pressed
                input.append((char) character);
            }

            System.out.println("You entered: " + input.toString());

        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }
}