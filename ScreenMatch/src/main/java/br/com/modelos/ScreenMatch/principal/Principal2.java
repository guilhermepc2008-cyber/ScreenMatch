package br.com.modelos.ScreenMatch.principal;

import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.Models.DateTemporada;
import br.com.modelos.ScreenMatch.Models.Episodio;
import br.com.modelos.ScreenMatch.Models.Serie;
import br.com.modelos.ScreenMatch.repositey.EpisodeoRepository;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDados;
import br.com.modelos.ScreenMatch.service.Extraitemporada;
import br.com.modelos.ScreenMatch.repositey.SerieRepository;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Principal2 {
    private static Scanner leitura = new Scanner(System.in);

    private static final String CHAVE = System.getenv("APIKEY");

    private static final String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private static final String ENDERECO2 = "&apikey=";

    private static ConverteDados converte = new ConverteDados();

    private static List<DataSerie> dadosserie = new ArrayList<>();


    public static void Exibemenu(SerieRepository repositorioSerie, EpisodeoRepository episodeoRepository) throws Exception {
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
                    buscarSerieWeb(repositorioSerie);
                    break;
                case 2:
                    extraiepisodeo(repositorioSerie);
                    break;

                case 0:
                    System.out.println("ENCERRANDO  APLICAÇÃO");
                    break;

                case 3:
                    listarseriesbuscadas(repositorioSerie);
                    break;

                default:
                    System.out.println("O QUE VOCÊ DIGITOU NÃO CORRESPONDE AO MENU");

            }
        }
    }

    private static void buscarSerieWeb(SerieRepository r) throws Exception {
        Serie dataserie = extraiinformacao();
        if (dataserie.getTitulo() == null) {
            System.out.println("SERIE NÃO ENCONTRADA");
        } else if (r.existsByTituloIgnoreCase(dataserie.getTitulo())) {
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
                    dataserie.getTitulo(),
                    dataserie.getAvaliacao(),
                    dataserie.getTotalTemporadas(),
                    dataserie.getGenero(),
                    dataserie.getAtores(),
                    dataserie.getSinopse(),
                    dataserie.getPoster()
            ));
        } else {
            r.save(dataserie);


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
                    dataserie.getTitulo(),
                    dataserie.getAvaliacao(),
                    dataserie.getTotalTemporadas(),
                    dataserie.getGenero(),
                    dataserie.getAtores(),
                   dataserie.getSinopse(),
                    dataserie.getPoster()
            ));
        }
    }

    private static Serie extraiinformacao() throws Exception {
        System.out.println("DÍGITE O NOME DA SÉRIE QUE DESEJA CONSULTAR");
        leitura.nextLine();
        var nomeserie = URLEncoder.encode(leitura.nextLine(), StandardCharsets.UTF_8);
        String enderecoCompleto = ENDERECO1 + nomeserie + ENDERECO2 + CHAVE;
        var json = ConsumoAPI.ObterDados(enderecoCompleto);
        DataSerie serieescolhida = converte.extrairDados(json, DataSerie.class);
        Serie serie = new Serie(serieescolhida);
        return serie;

    }

    private static void extraiepisodeo(SerieRepository repository) throws Exception {
        System.out.println("DÍGITE O NOME DAS SÉRIES SALVA POR VOCÊ QUE VOCÊ DESEJA VISUALIZAR");
        leitura.nextLine();
        var nome = leitura.nextLine();
        Optional<Serie> seriebuscada = repository.findByTituloIgnoreCase(nome);

        seriebuscada.ifPresentOrElse(e -> {
            Serie serieencontrada = seriebuscada.get();
            serieencontrada.apresentarTodosEpisdeos();
                }
                ,
                () -> System.out.println("SERIE NAO ENCONTRADA")
        );
    }


    private static void listarseriesbuscadas(SerieRepository repository) throws Exception{
        List<Serie> listaserie = repository.findAll();
        listaserie.stream().sorted(Comparator.comparing(Serie::getGenero)).forEach(System.out::println);


    }


}
