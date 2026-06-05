import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class principalComBusca {
  public   static void main() throws IOException, InterruptedException {
      Scanner leitura = new Scanner(System.in);
      String minhachave =   System.getenv("APIKEY");
      System.out.println("QUAL FILME VOCÊ DESEJA VER?");
      String titulo = leitura.nextLine();
      String endereco ="https://www.omdbapi.com/?t=" + titulo + "&apikey=" + minhachave;

    HttpClient carteiro = HttpClient.newHttpClient();
    HttpRequest pacote = HttpRequest.newBuilder().uri(URI.create(endereco)).build();
    HttpResponse<String> retorno = carteiro.send(pacote, HttpResponse.BodyHandlers.ofString());


      System.out.println(retorno.body());




    }
}
