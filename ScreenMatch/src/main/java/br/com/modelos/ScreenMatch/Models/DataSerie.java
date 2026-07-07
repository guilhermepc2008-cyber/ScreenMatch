package br.com.modelos.ScreenMatch.Models;


import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DataSerie(
         @JsonAlias("Title") String titulo
        ,@JsonAlias("totalSeasons") Integer totalTemperodas
        ,@JsonAlias("imdbRating") String avaliacao) {
}
