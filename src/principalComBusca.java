import br.com.filme.excecao.AnoInvalido;
import br.com.filme.excecao.SemAnoEstabelecido;
import br.com.filme.modelos.Titulo;
import br.com.filme.modelos.ombd;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class principalComBusca {
    public static void main(String[] args) throws Exception {
        Scanner leitura = new Scanner(System.in);
        String minhachave = System.getenv("APIKEY");
        List<Titulo> listatitulos = new ArrayList<>();
        String titulo = "";
        while (true) {
            System.out.println("QUAL FILME VOCÊ DESEJA VER?");
            titulo = URLEncoder.encode(leitura.nextLine(), StandardCharsets.UTF_8);
            if(titulo.equalsIgnoreCase("Sair")){
                break;
            }
            String endereco = "https://www.omdbapi.com/?t=" + titulo + "&apikey=" + minhachave;
            try {
                HttpClient carteiro = HttpClient.newHttpClient();
                HttpRequest pacote = HttpRequest.newBuilder().uri(URI.create(endereco)).build();
                HttpResponse<String> retorno = carteiro.send(pacote, HttpResponse.BodyHandlers.ofString());

                System.out.println(retorno.body());

                Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).setLenient().create();
                ombd OMDB = gson.fromJson(retorno.body(), ombd.class);
                //   try {
                FileWriter escrita = new FileWriter("Títulos.txt");
                Titulo meuT = new Titulo(OMDB);
                listatitulos.add(meuT);
                escrita.write(meuT.toString());
                escrita.close();
                System.out.println(meuT);
            } catch (NumberFormatException z) {
                System.out.println("Ocorreu um erro");
                System.out.println(z.getMessage());
            } catch (IllegalArgumentException a) {
                System.out.println("Erro na Busca");
            } catch (AnoInvalido a) {
                System.out.println(a.getMessage());
            } catch (SemAnoEstabelecido s) {
                System.out.println(s.getMessage());
            } finally {
                System.out.println("PROGRAMA FINALIZADO");
            }


        }
        System.out.println(listatitulos);
    }

}
