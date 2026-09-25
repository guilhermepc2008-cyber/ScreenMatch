package br.com.modelos.ScreenMatch.service;

import br.com.modelos.ScreenMatch.models.Categoria;
import br.com.modelos.ScreenMatch.models.dto.EpisodeoDTO;
import br.com.modelos.ScreenMatch.models.dto.SerieDTO;
import br.com.modelos.ScreenMatch.models.entity.Episodio;
import br.com.modelos.ScreenMatch.models.entity.Serie;
import br.com.modelos.ScreenMatch.repository.EpisodeoRepository;
import br.com.modelos.ScreenMatch.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RepositoryService {
    @Autowired
    SerieRepository serieRepository;
    @Autowired
    EpisodeoRepository episodeoRepository;

    //VERIFICA SE  A SERIE EXISTE
    public boolean verificarSerieExiste(String nome) {
        return serieRepository.existsByTituloIgnoreCase(nome);
    }

    // RETORNA A SERIE ENCONTRADA SOMENTE PELO TRECHO
    public Optional<Serie> buscarseriepelotrecho(String trecho) {
        return serieRepository.findByTituloContainingIgnoreCase(trecho);
    }

    // BUSCA SERIE PELO NOME INTEIRO
    public Optional<Serie> buscarSeriepelonomeinteiro(String titulo) {
        return serieRepository.findByTituloIgnoreCase(titulo);
    }

    // SALVA UMA SÉRIE
    public void salvarSerie(Serie serie) {
        serieRepository.save(serie);
    }

    // SALVA UM EPISÓDEO
    public void salvarEpisodeo(Episodio episodeo) {
        episodeoRepository.save(episodeo);
    }

    // RETORNA TODAS AS SERIES
    public List<SerieDTO> listarSerie() {
        return converteDTO(serieRepository.findAll());
    }

    // BUSCA UMA LISTA QUE CONTENHA O NOME DE DETERMINADO AUTOR
    public List<Serie> buscarSerieAutor(String nome_autor) {
        return serieRepository.findByAtoresContainingIgnoreCase(nome_autor);
    }

    // BUSCAR AS SERIES  COM MAIS NOTA DE UM ATOR
    public List<Serie> buscarSerieAutorMaisNota(String nome) {
        return serieRepository.buscaporatores(nome);
    }

    // APRESENTA AS TOP 10 MELHORES SERIES
    public List<SerieDTO> apresentarTop5() {
        return converteDTO(serieRepository.top5eries());
    }

    // BUSCA A SERIE PELA CATEGORIA
    public List<SerieDTO> buscarSerieCategoria(Categoria categoria) {
        return converteDTO(serieRepository.findByGenero(categoria));
    }

    // BUSCA SOMENTE AS SERIES QUE CONTENHAM NO MAXIMO, AS TEMPORADAS QUE FOI PASSADO POR PARÂMETRO
    public List<Serie> buscarSeriacMaxTemporada(Integer tempordada) {
        return serieRepository.seriesporTemporadaeAvaliacao(tempordada);
    }

    // RETORNA TODOS OS EPISODEOS DA SERIE
    public List<Episodio> episodeodaSerie(Serie serie) {
        return episodeoRepository.findBySerie(serie);
    }

    public List<Episodio> top5Episodeo(Serie serie){
        return episodeoRepository.top5EpisodeoPorSerie(serie);
    }

    public Map<Integer ,List<Episodio>> top5EpisodeoTemporada(Serie serie) {
        List<Episodio> todosEpisodios = episodeoRepository.findBySerie(serie);


        return todosEpisodios.stream().collect(Collectors.groupingBy(
                Episodio::getNumerotemporada, Collectors.collectingAndThen(Collectors.toList(), lista -> lista.stream().
                        sorted(Comparator.comparing(Episodio::getAvaliacao).reversed()).limit(5).toList())
        ));
    }

    public List<SerieDTO> lancamentosSeries(){
        return converteDTO(serieRepository.lancamentoSeries());
    }

    public SerieDTO buscarSerieId(Long id){
        Optional<Serie> serie = serieRepository.findById(id);
        if(serie.isPresent()){
             SerieDTO serieDTO = new SerieDTO(serie.get().getId(), serie.get().getTitulo(), serie.get().getTotalTemporadas(),
                    serie.get().getAvaliacao(), serie.get().getGenero(), serie.get().getAtores(), serie.get().getPoster(), serie.get().getSinopse());
            return serieDTO;

        }
        return null;
    }


    public List<EpisodeoDTO> obterTodasTemporadas(Long id) {
        Optional<Serie> serie = serieRepository.findById(id);
        if (serie.isPresent()) {
            return serie.get().getEpisodios().stream()
                    .map(e -> new EpisodeoDTO(e.getNumerotemporada(), e.getTitle(), e.getNumeroEpisodeo()))
                    .toList();
        }
        return null;
    }

  

    private List<SerieDTO> converteDTO(List<Serie> lista){
        return lista.stream().map(s -> new SerieDTO(s.getId(),
                s.getTitulo(),
                s.getTotalTemporadas(),
                s.getAvaliacao(),
                s.getGenero(),
                s.getAtores(),
                s.getPoster(),
                s.getSinopse()


        )).toList();

    }

    public List<EpisodeoDTO> obterTempordadaEspecifica(Long id, Integer id_temporada ) {
        Optional<Serie> serie = serieRepository.findById(id);
        if (serie.isPresent()) {
            return serie.get().getEpisodios().stream().filter(e -> e.getNumerotemporada() == id_temporada)
                    .map(e -> new EpisodeoDTO(e.getNumerotemporada(), e.getTitle(), e.getNumeroEpisodeo()))
                    .toList();
        }
        return null;
    }
}
