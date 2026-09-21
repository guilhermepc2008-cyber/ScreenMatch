package br.com.modelos.ScreenMatch.principal;

import br.com.modelos.ScreenMatch.models.*;
import br.com.modelos.ScreenMatch.models.dto.DataSerie;
import br.com.modelos.ScreenMatch.models.entity.Episodio;
import br.com.modelos.ScreenMatch.models.entity.Serie;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDados;
import br.com.modelos.ScreenMatch.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Component
public class Principal2 {
    private Scanner leitura = new Scanner(System.in);

    private final String CHAVE = System.getenv("APIKEY");

    private final String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private final String ENDERECO2 = "&apikey=";

    private ConverteDados converte = new ConverteDados();

    private List<DataSerie> dadosserie = new ArrayList<>();
    private List<Serie> series = new ArrayList<>();

    @Autowired
    RepositoryService servicos;


    public void Exibemenu() throws Exception {
        var opcao = -1;
        System.out.println("SEJA BEM VINDO AO SCREENMATCH");
        while (opcao != 0) {
            System.out.println("""
                    MENU:
                    
                    1 - BUSCAR SÉRIE
                    2 - MOSTRAR SERIES BUSCADAS
                    3 - MOSTRAR SERIES QUE UM ATOR ATUOU
                    4 - AS TOP 10 SERIES DA PLATAFORMA
                    5 - BUSCAR SERIE POR CATEGORIA
                    6 - BUSCAR SERIE COM UM NÚMERO MAXIMO DE TEMPORADAS E COM AS MELHORES AVALIAÇÕES
                    0 - SAIR
                    
                    """);

            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {

                case 1:
                    buscarSerieWeb();
                    break;
                case 2:
                    listarseriesbuscadas();

                    break;

                case 0:
                    System.out.println("ENCERRANDO  APLICAÇÃO");
                    break;

                case 3:
                    listarseriesbuscadas();

                    break;
                case 4:
                    apresentarTop5Serie();
                    break;
                case 5:
                    buscarseriescategorias();
                    break;
                case 6:
                    buscarseriecomnumerotemporadaeavaliacao();
                    break;
                default:
                    System.out.println("O QUE VOCÊ DIGITOU NÃO CORRESPONDE AO MENU");

            }
        }
    }

    private void buscarseriecomnumerotemporadaeavaliacao() {
        System.out.println("DIGITE A QUANTIDADE DE TEMPORADAS MÁXIMA QUE VOCÊ DESEJA ESTABELECER");
        Integer numero = leitura.nextInt();
        List<Serie> serieencontradas = servicos.buscarSeriacMaxTemporada(numero);
        if (serieencontradas.isEmpty()) {
            System.out.println("NENHUMA SÉRIE ENCONTRADA");
        } else {
            serieencontradas.forEach(System.out::println);
        }
    }

    private void buscarseriescategorias() {
        System.out.println("DIGITE A CATEGORIA QUE VOC6E DESEJA VER");
        var categoria = leitura.nextLine();
        List<Serie> seriesencontradas = servicos.buscarSerieCategoria(Categoria.encontrarENum(categoria));
        if (seriesencontradas.isEmpty()) {
            System.out.println("NENHUMA SERIE ENCONTRADA");
        } else {
            seriesencontradas.forEach(System.out::println);
        }
    }

    private void apresentarTop5Serie() {
        List<Serie> serieencontradas = servicos.apresentarTop10();
        if (serieencontradas.isEmpty()) {
            System.out.println("NENHUMA SÉRIE ENCONTRADA, SEU BANCO ESTA VAZIO ");
        } else {
            int cont = 1;
            for (Serie serie : serieencontradas) {
                System.out.println("TOP " + cont);
                System.out.println(serie);
                cont++;
            }
        }
    }

    private void buscarSeriesporautor() {
        System.out.println("QUAL NOME DO AUTOR VOCÊ DESEJA BUSCAR?");
        var nome = leitura.nextLine();
        List<Serie> serieencontradas = servicos.buscarSerieAutorMaisNota(nome);
        if (serieencontradas.isEmpty()) {
            System.out.println("NENHUMA SÉRIE ENCONTRADA PARA O(A) ATOR(A) " + nome);
        } else {
            serieencontradas.forEach(System.out::println);
        }
    }

    private void buscarSerieWeb() throws Exception {
        Serie dataserie = extraiinformacao();
        if (dataserie.getTitulo() == null) {
            System.out.println("SERIE NÃO ENCONTRADA");
        } else {
            if (dataserie.getId() == null) {
                servicos.salvarSerie(dataserie);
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
            opcaoepisodeo(dataserie);
        }
    }

    private Serie extraiinformacao() throws Exception {
        System.out.println("DÍGITE O NOME DA SÉRIE QUE DESEJA CONSULTAR");
        var nome = leitura.nextLine();
        Optional<Serie> seriebuscada = servicos.buscarseriepelotrecho(nome);
        if (seriebuscada.isPresent()) {
            return seriebuscada.get();
        } else {
            var nomeserie = URLEncoder.encode(nome, StandardCharsets.UTF_8);
            String enderecoCompleto = ENDERECO1 + nomeserie + ENDERECO2 + CHAVE;
            var json = ConsumoAPI.ObterDados(enderecoCompleto);
            DataSerie serieescolhida = converte.extrairDados(json, DataSerie.class);
            Serie serie = new Serie(serieescolhida);

            return serie;

        }
    }




    private void listarseriesbuscadas() throws Exception {
        series = servicos.listarSerie();
        series.stream().sorted(Comparator.comparing(Serie::getTitulo)).forEach(System.out::println);


    }

    public void opcaoepisodeo(Serie serie) {
        var opcao = -1;
        System.out.println("OPÇÕES EPISODEOS: ");
        while (opcao != 0) {
            System.out.println("""
                    MENU:
                    
                    1 - VER TODOS OS EPISODEOS DESTA SERIE
                    2 - VER OS TOP 5 EPISODEOS DA SERIE
                    3 - VER OS TOP 5 EPISODEOS POR TEMPORDA
                    0 - SAIR
                    
                    """);
            opcao = leitura.nextInt();
            leitura.nextLine();
            switch (opcao) {
                case 1:
                    vertodososepisdoeosdaserie(serie);
                    break;
                case 2:
                    verotop5Serie(serie);
                    break;
                case 3:
                    vertop5portemporada(serie);
                    break;
                case 0:
                    System.out.println("ENCERRANDO A APLICAÇÃO");
                    break;
                default:
                    System.out.println("OPCÇÃO NÃO ENCONTRADA");
            }


        }


    }

    private void vertodososepisdoeosdaserie(Serie serie) {
        List<Episodio> episodeos = servicos.episodeodaSerie(serie);
        episodeos.forEach(System.out::println);
    }

    private void verotop5Serie(Serie serie){
        List<Episodio> episodios = servicos.top5Episodeo(serie);
        episodios.forEach(System.out::println);
    }

    private void vertop5portemporada(Serie serie){
        Map<Integer, List<Episodio>> episodeos = servicos.top5EpisodeoTemporada(serie);

        episodeos.forEach((temporada, episodios) -> {
            System.out.println("\n=== TEMPORADA " + temporada + " ===");
            episodios.forEach(System.out::println);
        });

    }


}
