package br.com.modelos.ScreenMatch.principal;

import br.com.modelos.ScreenMatch.Models.DataEpisodeo;
import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.Models.DateTemporada;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDadosSerie;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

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
        DataSerie serie = converte.extrairDados(json, DataSerie.class);
        System.out.println(serie);

        List<DateTemporada> ListaTemporadas = new ArrayList<>();

		System.out.println(" ");

		for(int i = 1; i <= serie.totalTemperodas(); i++){
			String json2 = ConsumoAPI.ObterDados(ENDERECO1 + nomeSerie + "&season=" + i + ENDERECO2 + CHAVE);
			DateTemporada temporada = converte.extrairDados(json2, DateTemporada.class);
			ListaTemporadas.add(temporada);
		}



        ListaTemporadas.forEach(t -> {

            System.out.println("TEMPORADA: " + t.NumeroTemperoda());

            t.episodeos().forEach
                (e -> System.out.println("NÚMERO DO EPISÓDEO: " + e.NumeroEpisodeo() + " NOME: "+  e.title()) );

        });

//        ListaTemporadas.forEach(t -> {
//            System.out.println("TOP 5 EPISÓDEOS TA TEMPORADA: " + t.NumeroTemperoda());
//
//            t.episodeos().stream().filter((DataEpisodeo a ) -> !a.avaliacao().equalsIgnoreCase("n/a")).
//                    sorted(Comparator.comparing((DataEpisodeo e) -> Double.parseDouble(e.avaliacao())).reversed())
//                    .limit(5).forEach(System.out::println);
//
//        });

        System.out.println(" ");
        List<DataEpisodeo> dadosEpisodeos = ListaTemporadas.stream().flatMap(t -> t.episodeos().stream()).collect(Collectors.toList());
        System.out.println(dadosEpisodeos);

        dadosEpisodeos.stream().filter(e -> !e.avaliacao().equalsIgnoreCase("n/a")).sorted(Comparator.comparing
                        ((DataEpisodeo e) -> Double.parseDouble(e.avaliacao()))
                .reversed()).limit(5).forEach(System.out::println);

        leitura.close();

    }



    }


