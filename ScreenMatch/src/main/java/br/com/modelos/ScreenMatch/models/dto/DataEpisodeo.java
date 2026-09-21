package br.com.modelos.ScreenMatch.models.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DataEpisodeo(
        @JsonAlias("Title") String title,
        @JsonAlias("Episode") Integer NumeroEpisodeo,
        @JsonAlias("imdbRating") String avaliacao,
        @JsonAlias("Released") String DataLancamento) {
}
