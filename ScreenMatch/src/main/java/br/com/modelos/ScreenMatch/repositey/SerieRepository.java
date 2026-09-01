package br.com.modelos.ScreenMatch.repositey;

import br.com.modelos.ScreenMatch.Models.Categoria;
import br.com.modelos.ScreenMatch.Models.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SerieRepository extends JpaRepository<Serie, Long> {

   // verifica se a serie existe
   boolean existsByTituloIgnoreCase(String Titulo);
   // procura na coluna titulo o titulo da serie e retorna um optional
   Optional<Serie> findByTituloContainingIgnoreCase(String nomeSerie);
   Optional<Serie> findByTituloIgnoreCase(String nomeSerie);
   List<Serie> findByAtoresContainingIgnoreCase(String nome);
   List<Serie> findByAtoresContainingIgnoreCaseAndAvaliacaoGreaterThanEqual(String nome, Double nota);
   List<Serie> findTop10ByOrderByAvaliacaoDesc();
   List<Serie> findByGenero(Categoria categoria);
   List<Serie> findByTotalTemporadasLessThanEqualAndAvaliacaoGreaterThanEqual(Integer totalTemporadas, Double avaliacao);

}
