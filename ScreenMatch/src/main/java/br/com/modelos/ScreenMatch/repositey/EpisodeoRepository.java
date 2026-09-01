package br.com.modelos.ScreenMatch.repositey;

import br.com.modelos.ScreenMatch.Models.Episodio;
import br.com.modelos.ScreenMatch.Models.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EpisodeoRepository extends JpaRepository<Episodio, Long> {
  List<Episodio>  findBySerie(Serie serie);
}
