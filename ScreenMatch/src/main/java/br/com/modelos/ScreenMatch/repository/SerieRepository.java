package br.com.modelos.ScreenMatch.repository;

import br.com.modelos.ScreenMatch.models.Categoria;
import br.com.modelos.ScreenMatch.models.entity.Serie;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SerieRepository extends JpaRepository<Serie, Long> {

    // verifica se a serie existe
    boolean existsByTituloIgnoreCase(String Titulo);

    // procura na coluna titulo o titulo da serie e retorna um optional
    Optional<Serie> findByTituloContainingIgnoreCase(String nomeSerie);

    //Busca o nome exato do titulo
    Optional<Serie> findByTituloIgnoreCase(String nomeSerie);

    // Busca serie pelo nome do ator
    List<Serie> findByAtoresContainingIgnoreCase(String nome);

    // Buscar todas as seires que possuem um nome de um ator e que avaliação seja maior ou gual o  numero informado
    @Query("select s from Serie s where lower(s.atores) like lower (concat('%', :nome, '%')) and s.avaliacao >= 8.2")
    List<Serie> buscaporatores(@Param("nome") String nome);

    @Query("select s from Serie s order by s.avaliacao desc limit 5")
    List<Serie> top5eries();

    List<Serie> findByGenero(Categoria categoria);

    @Query("select s from Serie s  WHERE s.totalTemporadas <= :numeroTemporada And s.avaliacao >= 8.5")
    List<Serie> seriesporTemporadaeAvaliacao(@Param("numeroTemporada") Integer numeroTemporada);

    @Query("SELECT s FROM Serie s JOIN s.episodios e GROUP BY s.id ORDER BY MAX(e.dataLancamento) DESC")
    List<Serie> lancamentoSeries();

    List<Serie> findTop5ByOrderByEpisodiosDataLancamentoDesc();


}
