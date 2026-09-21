package br.com.modelos.ScreenMatch.models.dto;

import java.time.LocalDate;

public record EpisodeoDTO( Long id_episodeo,
         Integer numerotemporada,
         String title,
         Integer NumeroEpisodeo,
         double avaliacao,
         LocalDate DataLancamento) {
}
