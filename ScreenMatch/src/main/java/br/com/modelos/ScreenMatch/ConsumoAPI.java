package br.com.modelos.ScreenMatch;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {
    public static String ObterDados(String endreco) throws Exception{
        HttpClient carteiro = HttpClient.newHttpClient();
        HttpRequest pacote = HttpRequest.newBuilder().uri(URI.create(endreco)).build();
        HttpResponse<String> response = carteiro.send(pacote, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        String json = response.body();
        return json;
    }
}
