package br.com.modelos.ScreenMatch.service;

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
    public  boolean VerificaraSerieexiste(String nome){
        return serieRepository.existsByTituloIgnoreCase(nome);
    }
    // RETORNA A SERIE ENCONTRADA SOMENTE PELO TRECHO
    public Optional<Serie> Buscarseriepelotrecho(String trecho){
        return serieRepository.findByTituloContainingIgnoreCase(trecho);
    }

    public Optional<Serie> BuscarSeriepelonomeinteiro(String titulo){
        return serieRepository.findByTituloIgnoreCase(titulo);
    }

    public void Salvarserie(Serie serie){
        serieRepository.save(serie);
    }

    public void Salvarepisodeo(Episodio episodeo){
        episodeoRepository.save(episodeo);
    }

    public List<Serie> Listarserie(){
        return serieRepository.findAll();
    }


}
