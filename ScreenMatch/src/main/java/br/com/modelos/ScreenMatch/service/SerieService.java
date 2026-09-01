package br.com.modelos.ScreenMatch.service;

import br.com.modelos.ScreenMatch.Models.Categoria;
import br.com.modelos.ScreenMatch.Models.Episodio;
import br.com.modelos.ScreenMatch.Models.Serie;
import br.com.modelos.ScreenMatch.repositey.EpisodeoRepository;
import br.com.modelos.ScreenMatch.repositey.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SerieService {
    @Autowired
    SerieRepository serieRepository;
    @Autowired
    EpisodeoRepository episodeoRepository;

    //VERIFICA SE  A SERIE EXISTE
    public  boolean verificarSerieExiste(String nome){
        return serieRepository.existsByTituloIgnoreCase(nome);
    }
    // RETORNA A SERIE ENCONTRADA SOMENTE PELO TRECHO
    public Optional<Serie> buscarseriepelotrecho(String trecho){
        return serieRepository.findByTituloContainingIgnoreCase(trecho);
    }
    // BUSCA SERIE PELO NOME INTEIRO
    public Optional<Serie> buscarSeriepelonomeinteiro(String titulo){
        return serieRepository.findByTituloIgnoreCase(titulo);
    }

    // SALVA UMA SÉRIE
    public void salvarSerie(Serie serie){
        serieRepository.save(serie);
    }

    // SALVA UM EPISÓDEO
    public void salvarEpisodeo(Episodio episodeo){
        episodeoRepository.save(episodeo);
    }

    // RETORNA TODAS AS SERIES
    public List<Serie> listarSerie(){
        return serieRepository.findAll();
    }

    public List<Serie> buscarSerieAutor(String nome_autor){
        return serieRepository.findByAtoresContainingIgnoreCase(nome_autor);
    }

    public List<Serie> buscarSerieAutorMaisNota(String nome){
        return serieRepository.buscaporatores(nome);
    }

    public List<Serie> apresentarTop10(){
        return serieRepository.findTop10ByOrderByAvaliacaoDesc();
    }

    public List<Serie> buscarSerieCategoria(Categoria categoria){
        return serieRepository.findByGenero(categoria);
    }

    public List<Serie> buscarSeriacMaxTemporada(Integer tempordada){
        return serieRepository.seriesporTemporadaeAvaliacao(tempordada);
    }

    public List<Episodio> episodeodaSerie(Serie serie){
        return episodeoRepository.findBySerie(serie);
    }


}
