package kata5;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    private final static String address = "http://localhost:8080";
    private static final List<String> ROUTES = List.of("/api/v1/fibonacci/", "/api/v2/fibonacci/");

    static void main() throws InterruptedException, IOException {
        try (HttpClient client = client()) {
            while (true) {
                int terms = ThreadLocalRandom.current().nextInt(1, 48);
                for(String route : ROUTES) {
                    HttpRequest request = request(route,terms);
                    CompletableFuture<HttpResponse<String>> future = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
                    future.thenAccept(response -> showResponse(route, response));
                }
                Thread.sleep(500);
            }
        }
    }

    private static void showResponse(String route, HttpResponse<String> response) {
        if (response.statusCode() / 100 != 2) System.out.println(route + " -> NGINX response " + response.statusCode());
        else {
            String node = response.headers().firstValue("X-Node").orElse("unknown");
            System.out.println(route + " -> Node: " + node + " | Body: " + response.body());
        }
    }

    private static HttpRequest request(String route, int terms) {
        return HttpRequest.newBuilder(URI.create(address).resolve( route + "?n=" + terms))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
    }

    private static HttpClient client() {
        return HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build();
    }
}
