import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class WebContentFetcher {
    
    // Custom exceptions
    static class InvalidURLException extends Exception {
        public InvalidURLException(String message) { super(message); }
    }
    
    static class NetworkException extends Exception {
        public NetworkException(String message) { super(message); }
    }
    
    static class ResourceUnavailableException extends Exception {
        public ResourceUnavailableException(String message) { super(message); }
    }

    public static String fetchContent(String urlString) 
            throws InvalidURLException, NetworkException, ResourceUnavailableException {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int statusCode = connection.getResponseCode();
            if (statusCode != HttpURLConnection.HTTP_OK) {
                throw new ResourceUnavailableException("HTTP Error: " + statusCode + " - " + connection.getResponseMessage());
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder content = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();
            
            return content.toString();

        } catch (MalformedURLException e) {
            throw new InvalidURLException("Invalid URL format: " + e.getMessage());
        } catch (IOException e) {
            throw new NetworkException("Network error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter URL to fetch: ");
        String url = scanner.nextLine().trim();
        scanner.close();

        try {
            String content = fetchContent(url);
            System.out.println("\nFetched content (first 200 characters):\n" + 
                content.substring(0, Math.min(content.length(), 200)) + "...");
        } 
        catch (InvalidURLException e) {
            System.out.println("Invalid URL Error: " + e.getMessage());
        } 
        catch (NetworkException e) {
            System.out.println("Network Error: " + e.getMessage());
        } 
        catch (ResourceUnavailableException e) {
            System.out.println("Resource Error: " + e.getMessage());
        }
    }
}