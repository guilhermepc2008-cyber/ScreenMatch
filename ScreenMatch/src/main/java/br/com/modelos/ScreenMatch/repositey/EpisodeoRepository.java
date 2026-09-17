package br.com.modelos.ScreenMatch.repositey;

import br.com.modelos.ScreenMatch.Models.Episodio;
import br.com.modelos.ScreenMatch.Models.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EpisodeoRepository extends JpaRepository<Episodio, Long> {
    List<Episodio> findBySerie(Serie serie);

    @Query("select e from Episodio e where e.title ilike %:trecho%")
    Optional<Episodio> buscarepisodeopelotrecho(String trecho);

    @Query("select e from Episodio e where e.serie = :serie order by e.avaliacao limit 5")
    List<Episodio> top5EpisodeoPorSerie(@Param("serie") Serie serie);

    @Query("select e from Episodio e where e.serie = :serie and YEAR(e.DataLancamento) > :ano")
    List<Episodio> buscarEpisodiosLancadosApos(@Param("serie") Serie serie,@Param("ano") int ano);


}
