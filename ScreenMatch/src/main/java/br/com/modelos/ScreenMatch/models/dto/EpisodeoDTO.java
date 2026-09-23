package br.com.modelos.ScreenMatch.models.dto;

import java.time.LocalDate;

public record EpisodeoDTO( Long id_episodeo,
         Integer numeroTemporada,
         String title,
         Integer numeroEpisodeo,
         double avaliacao,
         LocalDate dataLancamento) {
}
