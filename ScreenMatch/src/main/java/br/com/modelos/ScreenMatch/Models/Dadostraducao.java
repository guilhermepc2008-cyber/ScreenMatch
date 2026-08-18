package br.com.modelos.ScreenMatch.Models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record   Dadostraducao(@JsonAlias("translatedText") String textotraduzido) {
}
