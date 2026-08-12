package br.com.modelos.ScreenMatch.principal;

import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.Models.DateTemporada;
import br.com.modelos.ScreenMatch.Models.Serie;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDados;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal2 {
    private static Scanner leitura = new Scanner(System.in);

    private static final String CHAVE = System.getenv("APIKEY");

    private static final String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private static final String ENDERECO2 = "&apikey=";

    private static ConverteDados converte = new ConverteDados();

    private static List<DataSerie> dadosserie = new ArrayList<>();


    public static void Exibemenu() throws Exception {
        var opcao = -1;
        System.out.println("SEJA BEM VINDO AO SCREENMATCH");
        while (opcao != 0) {
            System.out.println("""
                    MENU:
                    
                    1 - BUSCAR SÉRIE
                    2 - BUSCAR EPISÓDEO
                    3 - MOSTRAR SERIES BUSCADAS
                    0 - SAIR
                    
                    """);

            opcao = leitura.nextInt();

            switch (opcao) {

                case 1:
                    buscarSerieWeb();
                    break;

                case 2:
                    extraiepisodeo();
                    break;

                case 0:
                    System.out.println("ENCERRANDO  APLICAÇÃO");
                    break;

                case 3:
                    listarseriesbuscadas();
                    break;

                default:
                    System.out.println("O QUE VOCÊ DIGITOU NÃO CORRESPONDE AO MENU");

            }
        }
    }

    private static void buscarSerieWeb() throws Exception {
        DataSerie serie = extraiinformacao();
        if (serie.titulo() == null) {
            System.out.println("SERIE NÃO ENCONTRADA");
        } else {
            dadosserie.add(serie);
            System.out.println("""
                    
                    =========================================
                    🎬 SÉRIE ENCONTRADA: %s
                    =========================================
                    ⭐ Avaliação: %s
                    📺 Temporadas: %d
                    🎭 Gênero(s): %s
                    👥 Elenco: %s
                    📝 Sinopse: %s
                    🖼️ Pôster: %s
                    =========================================
                    """.formatted(
                    serie.titulo(),
                    serie.avaliacao(),
                    serie.totalTemperodas(),
                    serie.genero(),
                    serie.atores(),
                    serie.sinospe(),
                    serie.poster()
            ));
        }
    }

    private static DataSerie extraiinformacao() throws Exception {
        System.out.println("DÍGITE O NOME DA SÉRIE QUE DESEJA CONSULRTAR");
        leitura.nextLine();
        var nomeserie = URLEncoder.encode(leitura.nextLine(), StandardCharsets.UTF_8);
        String enderecoCompleto = ENDERECO1 + nomeserie + ENDERECO2 + CHAVE;
        var json = ConsumoAPI.ObterDados(enderecoCompleto);
        DataSerie serieescolhida = converte.extrairDados(json, DataSerie.class);

        return serieescolhida;

    }

    private static void extraiepisodeo() throws Exception {
        DataSerie serie = extraiinformacao();
        List<DateTemporada> Listatemporadas = new ArrayList<>();

        for (int i = 1; i <= serie.totalTemperodas(); i++) {
            String json2 = ConsumoAPI.ObterDados(ENDERECO1 + serie.titulo().replace(" ", "+") + "&season=" + i + ENDERECO2 + CHAVE);
            DateTemporada temporada = converte.extrairDados(json2, DateTemporada.class);
            Listatemporadas.add(temporada);
        }

        Listatemporadas.forEach(t -> {
            System.out.println("=== TEMPORADA " + t.NumeroTemperoda() + "===");
            t.episodeos().forEach(e -> System.out.println(String.format("""
                    NOME: %s
                    NÚMERO EP: %d
                    """, e.title(), e.NumeroEpisodeo())));

        });
    }


    private static void listarseriesbuscadas() throws Exception{
        List<Serie> listaserie = new ArrayList<>();
        listaserie = dadosserie.stream().map(d -> {
            try {
                return new Serie(d);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList());
        listaserie.stream().sorted(Comparator.comparing(Serie::getGenero)).forEach(System.out::println);
    }


}
