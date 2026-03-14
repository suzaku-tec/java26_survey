import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class Jep517 {
  public static void main(String[] args) throws Exception {
    var client = HttpClient.newHttpClient();
    var request = HttpRequest.newBuilder(URI.create("https://cloudflare-quic.com"))
                            .version(HttpClient.Version.HTTP_3)
                            .GET().build();
    var response = client.send(request, HttpResponse.BodyHandlers.ofString());
    System.out.println("Response Code: " + response.statusCode());
    System.out.println("Protocol Version: " + response.version());
    String htmlText = response.body();
    System.out.println("Response Body: " + htmlText.substring(0, 100) + "...");
  }
}
