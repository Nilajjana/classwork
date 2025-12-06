import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadBinaryFileWithExceptionHandling {
    public static void main(String[] args) {
        String filePath = ("/home/nilaj-jana/classwork/lab10/test.bin"); // Change this to the path of your binary file

        try (FileInputStream fis = new FileInputStream(filePath)) {
            int byteData;
            while ((byteData = fis.read()) != -1) {
                System.out.print(byteData + " ");
            }
            System.out.println("\nFile read successfully.");

        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found - " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error reading the file - " + e.getMessage());
        }
    }
}