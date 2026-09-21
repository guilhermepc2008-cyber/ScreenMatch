package br.com.modelos.ScreenMatch.models.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DateTemporada(
        @JsonAlias("Season") Integer NumeroTemperoda,
        @JsonAlias("Episodes") List<DataEpisodeo> episodeos) {
}
