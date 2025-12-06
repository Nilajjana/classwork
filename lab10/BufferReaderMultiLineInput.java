import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferReaderMultiLineInput {
    public static void main(String[] args) {
        System.out.println("Enter multiple lines of text (type 'exit' to stop):");

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while (true) {
                line = br.readLine();
                if ("exit".equalsIgnoreCase(line)) {
                    break;
                }
                System.out.println("You entered: " + line);
            }
        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }
}