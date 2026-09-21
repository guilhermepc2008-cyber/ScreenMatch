package br.com.modelos.ScreenMatch.controller;

import br.com.modelos.ScreenMatch.models.dto.EpisodeoDTO;
import br.com.modelos.ScreenMatch.models.dto.SerieDTO;
import br.com.modelos.ScreenMatch.models.entity.Serie;
import br.com.modelos.ScreenMatch.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SerieControler {
    @Autowired
    RepositoryService repository;

    @GetMapping("/series")
    public ResponseEntity<List<SerieDTO>> obterSeries(){
        return ResponseEntity.ok(repository.listarSerie().stream().map(s -> new SerieDTO(s.getId(),
                s.getTitulo(),
                s.getTotalTemporadas(),
                s.getAvaliacao(),
                s.getGenero(),
                s.getAtores(),
                s.getPoster(),
                s.getSinopse(),
                s.getEpisodios().stream().map(e -> new EpisodeoDTO(e.getId_episodeo(),e.getNumerotemporada(), e.getTitle(), e.getNumeroEpisodeo(), e.getAvaliacao(), e.getDataLancamento())).toList()

        )).toList());

    }



}
