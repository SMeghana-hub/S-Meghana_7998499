//Task 36: Fetch data from a public API (e.g., GitHub).
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientExample {

    public static void main(String[] args) {

        try {

            // create client
            HttpClient client = HttpClient.newHttpClient();

            // create request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com"))
                    .build();

            // send request and get response
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // print status code
            System.out.println("Status Code: " + response.statusCode());

            // print response body
            System.out.println("Response Body:");
            System.out.println(response.body());

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}