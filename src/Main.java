import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("DIGITE A MOEDA QUE DESEJA VERIFICAR: ");
        String moeda = sc.nextLine();

        String enderecoMoeda = "https://api.coingecko.com/api/v3/simple/price?ids=" + moeda + "&vs_currencies=usd&x_cg_demo_api_key=CG-8GKKrfaAw4N82nvZ56HYkQiL";


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(enderecoMoeda))
                .build();
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println)
                .join();

    }
}
