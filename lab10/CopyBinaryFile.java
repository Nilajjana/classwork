import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyBinaryFile {
    public static void main(String[] args) {
        String sourceFile = "source.bin"; // Change this to the source file path
        String destinationFile = "destination.bin"; // Change this to the destination file path

        try (FileInputStream fis = new FileInputStream(sourceFile);
             FileOutputStream fos = new FileOutputStream(destinationFile)) {

            byte[] buffer = new byte[1024]; // Buffer to improve performance
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
            System.out.println("File copied successfully.");

        } catch (IOException e) {
            System.err.println("Error during file copy: " + e.getMessage());
        }
    }
}