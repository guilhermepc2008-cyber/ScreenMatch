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
import br.com.modelos.ScreenMatch.service.SerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;
@Component
public class Principal2 {
    private  Scanner leitura = new Scanner(System.in);

    private  final String CHAVE = System.getenv("APIKEY");

    private  final String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private  final String ENDERECO2 = "&apikey=";

    private  ConverteDados converte = new ConverteDados();

    private  List<DataSerie> dadosserie = new ArrayList<>();
    private  List<Serie> series = new ArrayList<>();

    @Autowired
    SerieService servicos;


    public  void Exibemenu() throws Exception {
        var opcao = -1;
        System.out.println("SEJA BEM VINDO AO SCREENMATCH");
        while (opcao != 0) {
            System.out.println("""
                    MENU:
                    
                    1 - BUSCAR SÉRIE
                    2 - BUSCAR EPISÓDEO
                    3 - MOSTRAR SERIES BUSCADAS
                    4 - MOSTRAR SERIES QUE UM ATOR ATUOU
                    0 - SAIR
                    
                    """);

            opcao = leitura.nextInt();
            leitura.nextLine();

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
                case 4:
                    buscarSeriesporautor();
                    break;

                default:
                    System.out.println("O QUE VOCÊ DIGITOU NÃO CORRESPONDE AO MENU");

            }
        }
    }

    private void buscarSeriesporautor() {
        System.out.println("QUAL NOME DO AUTOR VOCÊ DESEJA BUSCAR?");
        var nome = leitura.nextLine();
        List<Serie> serieencontradas = servicos.Buscarseriepeloautormaisnota(nome);
        if(serieencontradas.isEmpty()){
            System.out.println("NENHUMA SÉRIE ENCONTRADA PARA O(A) ATOR(A) " + nome);
        } else {
            serieencontradas.forEach(System.out::println);
        }
    }

    private void buscarSerieWeb() throws Exception {
        Serie dataserie = extraiinformacao();
        if (dataserie.getTitulo() == null) {
            System.out.println("SERIE NÃO ENCONTRADA");
        }
        else {
            if(dataserie.getId() == null){
                servicos.Salvarserie(dataserie);
            }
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

    private  Serie extraiinformacao() throws Exception {
        System.out.println("DÍGITE O NOME DA SÉRIE QUE DESEJA CONSULTAR");
        var nome = leitura.nextLine();
        Optional<Serie> seriebuscada = servicos.Buscarseriepelotrecho(nome);
        if(seriebuscada.isPresent()){
            return seriebuscada.get();
        }
        else {
        var nomeserie = URLEncoder.encode(nome, StandardCharsets.UTF_8);
        String enderecoCompleto = ENDERECO1 + nomeserie + ENDERECO2 + CHAVE;
        var json = ConsumoAPI.ObterDados(enderecoCompleto);
        DataSerie serieescolhida = converte.extrairDados(json, DataSerie.class);
        Serie serie = new Serie(serieescolhida);

        return serie;

    }
        }

    private void extraiepisodeo() throws Exception {
        System.out.println("DÍGITE O NOME DAS SÉRIES SALVA POR VOCÊ QUE VOCÊ DESEJA VISUALIZAR");
        var nome = leitura.nextLine();
        Optional<Serie> seriebuscada = servicos.BuscarSeriepelonomeinteiro(nome);

        seriebuscada.ifPresentOrElse(e -> {
            Serie serieencontrada = seriebuscada.get();
            serieencontrada.apresentarTodosEpisdeos();
                }
                ,
                () -> System.out.println("SERIE NAO ENCONTRADA")
        );
    }


    private  void listarseriesbuscadas() throws Exception{
        series = servicos.Listarserie();
        series.stream().sorted(Comparator.comparing(Serie::getTitulo)).forEach(System.out::println);


    }


}
