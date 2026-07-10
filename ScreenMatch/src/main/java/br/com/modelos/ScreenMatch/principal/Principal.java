package br.com.modelos.ScreenMatch.principal;

import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDadosSerie;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Principal {
    private  static Scanner leitura = new Scanner(System.in);

    private static final String CHAVE = System.getenv("APIKEY");

    private static final  String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private static final  String ENDERECO2 = "&apikey=";

    private static ConverteDadosSerie  converte = new ConverteDadosSerie();


    public static void  exibirMenu() throws Exception {

        System.out.println("DÍGITE O NOME DA SÉRIE");

        String nomeSerie = URLEncoder.encode(leitura.nextLine(), StandardCharsets.UTF_8);
        String enderecoCompleto = ENDERECO1 + nomeSerie + ENDERECO2 + CHAVE;

        String json = ConsumoAPI.ObterDados(enderecoCompleto);
        DataSerie serie1 = converte.extrairDados(json, DataSerie.class);
        System.out.println(serie1);
        leitura.close();


    }

}
