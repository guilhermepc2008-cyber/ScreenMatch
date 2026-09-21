package br.com.modelos.ScreenMatch.models.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Dadosresponse(@JsonAlias("responseData") Dadostraducao response) {
}
