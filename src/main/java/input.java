import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class input{
    String url;
    String input;

    public input(){

    }
    public input(String url) throws IOException, URISyntaxException, InterruptedException {
        this.url = url;
        this.input=getInput(url);
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getInput() {
        return input;
    }

    public String getUrl() {
        return url;
    }

    public String getInput(String url) throws IOException, URISyntaxException, InterruptedException {
        input=makeCall(url);
        return input;
    }

    public String makeCall(String url) throws IOException, URISyntaxException, InterruptedException {
        String session_key="53616c7465645f5f1e368d721a124e5fbb1ea0c666d7525528aeee56a4aa7b50fc3c3b5d5ea15807dfa309e8a1447a5916c264a802886a318f9fe5e321a9de55";
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest req = HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("Cookie", "session=" + session_key)
                .header("User-Agent", "github.com/HarshilSheganlall (Java AOC client)")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                req,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status: " + response.statusCode());
        System.out.println("Body:\n" + response.body());

        return response.body();
    }
}