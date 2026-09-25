package br.com.modelos.ScreenMatch.controller;

import br.com.modelos.ScreenMatch.models.Categoria;
import br.com.modelos.ScreenMatch.models.dto.EpisodeoDTO;
import br.com.modelos.ScreenMatch.models.dto.SerieDTO;
import br.com.modelos.ScreenMatch.models.entity.Serie;
import br.com.modelos.ScreenMatch.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/series")
public class SerieControler {
    @Autowired
    RepositoryService repository;

    @GetMapping
    public ResponseEntity<List<SerieDTO>> obterSeries(){
        return ResponseEntity.ok(repository.listarSerie());

    }

    @GetMapping("/top5")
    public ResponseEntity<List<SerieDTO>> obterTop5Series(){
        return ResponseEntity.ok(repository.apresentarTop5());
    }

    @GetMapping("/lancamentos")
    public ResponseEntity<List<SerieDTO>> obterLancamentos(){
        return ResponseEntity.ok(repository.lancamentosSeries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SerieDTO> obterId(@PathVariable Long id){
        return ResponseEntity.ok(repository.buscarSerieId(id));
    }

    @GetMapping("/{id}/temporadas/todas")
    public ResponseEntity<List<EpisodeoDTO>> listarEpisdeos(@PathVariable Long id){
        return ResponseEntity.ok(repository.obterTodasTemporadas(id));
    }

    @GetMapping("/{id}/temporadas/{id_temporada}")
    public ResponseEntity<List<EpisodeoDTO>> listarEpisodeoTemporada(@PathVariable Long id,
                                                                     @PathVariable Integer id_temporada){
        return ResponseEntity.ok(repository.obterTempordadaEspecifica(id, id_temporada));
    }

    @GetMapping("/categoria/{nomeCategoria}")
    public ResponseEntity<List<SerieDTO>> obterSerieCategoria(@PathVariable String nomeCategoria){
        Categoria categoria = Categoria.encontrarENum(nomeCategoria);
        return ResponseEntity.ok(repository.buscarSerieCategoria(categoria));
    }







}
