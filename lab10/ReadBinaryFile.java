import java.io.FileInputStream;
import java.io.IOException;

public class ReadBinaryFile 
{
    public static void main(String[] args) 
    {
         

        try (FileInputStream fis = new FileInputStream(filePath)) 
        {
            int byteData;
            while ((byteData = fis.read()) != -1) 
            {
                System.out.print(byteData + " "); 
            }
        } 
        catch (IOException e) 
        {
            System.err.println("Error reading the file: " + e.getMessage());
        }
    }
}
