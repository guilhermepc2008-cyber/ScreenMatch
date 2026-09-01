package br.com.modelos.ScreenMatch.repositey;

import br.com.modelos.ScreenMatch.Models.Categoria;
import br.com.modelos.ScreenMatch.Models.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.JpqlQueryBuilder;

import java.util.List;
import java.util.Optional;

public interface SerieRepository extends JpaRepository<Serie, Long> {

   // verifica se a serie existe
   boolean existsByTituloIgnoreCase(String Titulo);
   // procura na coluna titulo o titulo da serie e retorna um optional
   Optional<Serie> findByTituloContainingIgnoreCase(String nomeSerie);
   Optional<Serie> findByTituloIgnoreCase(String nomeSerie);
   List<Serie> findByAtoresContainingIgnoreCase(String nome);

   @Query("select s from Serie s where lower(s.atores) like lower (concat('%', :nome, '%')) and s.avaliacao >= 8.2")
   List<Serie> buscaporatores(String nome);
   List<Serie> findTop10ByOrderByAvaliacaoDesc();
   List<Serie> findByGenero(Categoria categoria);

   List<Serie> findByTotalTemporadasLessThanEqualAndAvaliacaoGreaterThanEqual(Integer totalTemporadas, Double avaliacao);

   @Query("select s from Serie s WHERE s.totalTemporadas <= :numeroTemporada And s.avaliacao >= 8.5")
   List<Serie> seriesporTemporadaeAvaliacao(Integer numeroTemporada);

}
