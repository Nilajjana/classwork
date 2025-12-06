import java.io.FileReader;
import java.io.IOException;

public class ReadTextFileWithExceptionHandling {
    public static void main(String[] args) {
        String filePath = "input.txt"; // Change to your text file

        try (FileReader fr = new FileReader(filePath)) {
            int character;
            while ((character = fr.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println("\nFile read successfully.");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
