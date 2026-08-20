package br.com.modelos.ScreenMatch.repositey;

import br.com.modelos.ScreenMatch.Models.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SerieRepository extends JpaRepository<Serie, Long> {

   boolean existsByTituloIgnoreCase(String Titulo);
   Optional<Serie> findByTituloContainingIgnoreCase(String nomeSerie);
}
