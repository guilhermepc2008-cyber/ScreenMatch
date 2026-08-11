package br.com.modelos.ScreenMatch.principal;

import br.com.modelos.ScreenMatch.Models.DataEpisodeo;
import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.Models.DateTemporada;
import br.com.modelos.ScreenMatch.Models.Episodio;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDadosSerie;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.spi.ToolProvider.findFirst;

public class Principal {
    private static Scanner leitura = new Scanner(System.in);

    private static final String CHAVE = System.getenv("APIKEY");

    private static final String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private static final String ENDERECO2 = "&apikey=";

    private static ConverteDadosSerie converte = new ConverteDadosSerie();

    private static DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public static void exibirMenu() throws Exception {

        System.out.println("DÍGITE O NOME DA SÉRIE");

        // RECEBE O NOME DA SÉRIE E ENCODA ELA, LOGO APÓS FAZ O ENDEREÇO
        String nomeSerie = URLEncoder.encode(leitura.nextLine(), StandardCharsets.UTF_8);
        String enderecoCompleto = ENDERECO1 + nomeSerie + ENDERECO2 + CHAVE;

        //RECEBE A RESPOSTA DA API
        String json = ConsumoAPI.ObterDados(enderecoCompleto);
        // CONVERTE O QUE VEM DA API EM UMA SÉRIA
        DataSerie serie = converte.extrairDados(json, DataSerie.class);


        List<DateTemporada> ListaTemporadas = new ArrayList<>();

        System.out.println(" ");

//PEGA TODAS AS TEMPORADAS DE UMA SÉRIE E COLOCA EM UMA LISTA
        for (int i = 1; i <= serie.totalTemperodas(); i++) {
            String json2 = ConsumoAPI.ObterDados(ENDERECO1 + nomeSerie + "&season=" + i + ENDERECO2 + CHAVE);
            DateTemporada temporada = converte.extrairDados(json2, DateTemporada.class);
            ListaTemporadas.add(temporada);
        }


// APRESENTANDO TODOS OS EPISODEOS DA TEMPORADA
//        ListaTemporadas.forEach(t -> {
//
//            System.out.println("TEMPORADA: " + t.NumeroTemperoda());
//
//            t.episodeos().forEach
//                (e -> System.out.println("NÚMERO DO EPISÓDEO: " + e.NumeroEpisodeo() + " NOME: "+  e.title()) );
//
//        });

//         APRESENTANDO O TOP 5 DE CADA UMA DAS TEMPORADAS
//        ListaTemporadas.forEach(t -> {
//            System.out.println("TOP 5 EPISÓDEOS DA TEMPORADA: " + t.NumeroTemperoda());
//
//            t.episodeos().stream().filter((DataEpisodeo a ) -> !a.avaliacao().equalsIgnoreCase("n/a")).
//                    sorted(Comparator.comparing((DataEpisodeo e) -> Double.parseDouble(e.avaliacao())).reversed())
//                    .limit(5).forEach(System.out::println);
//
//        });
//
//        System.out.println(" ");

//        PEGANDO TODOS AS LISTAS QUE ESTÃO DENTRO DE TEMPORADAS E COLOCANDO EM LISTA SÓ
//        List<DataEpisodeo> dadosEpisodeos = ListaTemporadas.stream()
//                .flatMap(t -> t.episodeos().stream())
//                .collect(Collectors.toList());

        //APRESENTANDO O TOP 5 DE TODOS OS EPS
//        dadosEpisodeos.stream()
//                .filter(e -> !e.avaliacao().equalsIgnoreCase("n/a"))
//                .peek(e -> System.out.println("Verificando de a avaliaçao é nula " + e))
//                .sorted(Comparator.comparing((DataEpisodeo e) -> Double.parseDouble(e.avaliacao())).reversed())
//                .peek(e -> System.out.println("Fazendo a ordenação" + e))
//                .limit(5)
//                .peek(e -> System.out.println("Limitando em 5" + e))
//                .forEach(System.out::println);

        // PEGANDO A LISTA DENTRO DE TEMPORADA E COLOCANDO NA NOSSA LISTA DE EPISODEO
        List<Episodio> Listaepisodeo = ListaTemporadas.stream()
                .flatMap(t -> t.episodeos()
                        .stream().map(d -> new Episodio(t.NumeroTemperoda(), d))).collect(Collectors.toList());
        Listaepisodeo.forEach(System.out::println);

        // BUSCANDO UM EPISODEO POR UMA PALAVRA
        System.out.println("DÍGITE UMA PALAVRA DE UM EPISÓDEO PARA BUSCARMOS PARA VOCÊ");
        String trechotitulo = leitura.nextLine();

        Optional<Episodio> episodeodesejado = Listaepisodeo.stream().filter(e -> e.getTitle().toUpperCase().contains(trechotitulo.toUpperCase()))
                .findFirst();


        episodeodesejado.ifPresentOrElse(
                e -> System.out.println("EPISODEO ENCONTRADO! Temporada: " + e.getNumerotemporada()),
                () -> System.out.println("Episódio não encontrado com o título informado!")
        );

        // VERIFICA QUAIS EPISÓDEOS ESTÃO DEPOIS DO ANO INFORMADO
        System.out.println("\n");
        System.out.println("A partir de que ano você deseja ver os episodeos? ");
        var ano = leitura.nextInt();
        leitura.nextLine();
        LocalDate dataBusca = LocalDate.of(ano, 1, 1);

        Listaepisodeo.stream()
                .filter(a -> a.getDataLancamento() != null && a.getDataLancamento()
                        .isAfter(dataBusca))
                .forEach(e -> System.out.println(String.format("Temporada %02d | Episódio %02d - %-25s " +
                                "| Avaliação: %.1f | Lançamento: %s",
                        e.getNumerotemporada(),
                        e.getNumeroEpisodeo(),
                        "\"" + e.getTitle() + "\"",
                        e.getAvaliacao(),
                        e.getDataLancamento().format(f))));

        // MEDIA POR TEMPORADA
        Map<Integer, Double> avaliacaotemporada = Listaepisodeo.stream()
                .filter(e -> e.getAvaliacao() > 0.0)
                .collect
                        (Collectors.groupingBy(Episodio::getNumerotemporada, Collectors.averagingDouble(Episodio::getAvaliacao)));

        // COLETANDO ESTATISTICAS COMO: SOMA, MAX AVALIAÇÃO, MIN AVALIAÇÃO, MÉDIA TOTAL, QUANTIDADE DE AVALIAÇÕES E ENTRE OUTROS
        DoubleSummaryStatistics estatisticasdaserie = Listaepisodeo.stream()
                .filter(e -> e.getAvaliacao() > 0.0).
                collect(Collectors.summarizingDouble(Episodio::getAvaliacao));

        System.out.println(String.format("""
                MÉDIA TOTAL: %.2f
                QUANTIDADE AVALIAÇÕES: %d
                MAIOR AVALIAÇÃO: %.2f
                MENOR AVALIAÇÃO: %.2f
                """, estatisticasdaserie.getAverage(), estatisticasdaserie.getCount(), estatisticasdaserie.getMax(), estatisticasdaserie.getMin()));

        // MODELANDO A APRESENTAÇÃO DAS MÉDIAS POR TEMPORADA
        avaliacaotemporada.forEach((temporada, mediatemp) ->
                System.out.println("TEMPORADA " + temporada + " MEDIA: " + mediatemp));

        Optional<Episodio> episodeocommenoravaliacao = Listaepisodeo.stream()
                .filter(e -> e.getAvaliacao() > 0.0)
                .min(Comparator.comparing(Episodio::getAvaliacao));

        Optional<Episodio> episodeocommaioravaliacao = Listaepisodeo.stream()
                .filter(e -> e.getAvaliacao() > 0.0)
                .max(Comparator.comparing(Episodio::getAvaliacao));

        System.out.println("EPISÓDEO COM MENOR AVALIAÇÃO: " + episodeocommenoravaliacao.get());
        System.out.println("EPISÓDEO COM MAIOR AVALIAÇÃO: " + episodeocommaioravaliacao.get());
        leitura.close();

    }


}


