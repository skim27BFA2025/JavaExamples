import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherAPIFetcher {

    public static void main(String[] args) {
        // 1. Define the API URL
        String apiUrl = "https://api.dicebear.com/6.x/pixel-art/svg";

        // 2. The String variable to store the final result (JSON data)
        String jsonResponse = "";

        try {
            // Create a URL object
            URL url = new URL(apiUrl);

            // Open an HTTP connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Set the request method to GET
            connection.setRequestMethod("GET");

            // Get the response code (e.g., 200 for OK)
            int responseCode = connection.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) { // Check for success (200)

                // Read the response from the input stream
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();

                // Read all lines and append them to the StringBuilder
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }

                // Close the reader
                in.close();

                // Disconnect the connection
                connection.disconnect();

                // 3. Store the result in the 'jsonResponse' string
                jsonResponse = content.toString();

                // Optional: Print the result to the console for verification
                System.out.println("--- API Call Successful ---");
                System.out.println("Stored JSON Response (partial view): " + jsonResponse.substring(0, Math.min(jsonResponse.length(), 200)) + "...");

            } else {
                // Handle error responses (e.g., 404, 500)
                jsonResponse = "Error: HTTP Response Code " + responseCode;
                System.out.println(jsonResponse);
            }

        } catch (Exception e) {
            // Handle exceptions like network errors or invalid URL
            System.err.println("An exception occurred during the API call:");
            e.printStackTrace();
            jsonResponse = "Error: Exception occurred - " + e.getMessage();
        }

        // At this point, the 'jsonResponse' variable holds the API data or an error message.
        System.out.println("\n--- Final Status ---");
        System.out.println("The variable 'jsonResponse' now contains " +
                (jsonResponse.startsWith("Error") ? "an error message." : "the weather data (" + jsonResponse.length() + " characters)."));
    }
}
