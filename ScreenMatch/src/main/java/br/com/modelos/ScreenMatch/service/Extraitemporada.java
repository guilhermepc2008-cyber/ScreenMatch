package br.com.modelos.ScreenMatch.service;

import br.com.modelos.ScreenMatch.models.dto.DataSerie;
import br.com.modelos.ScreenMatch.models.dto.DateTemporada;

import java.util.ArrayList;
import java.util.List;


public class Extraitemporada {
    private static final String CHAVE = System.getenv("APIKEY");

    private static final String ENDERECO1 = "http://www.omdbapi.com/?t=";

    private static final String ENDERECO2 = "&apikey=";

    private static ConverteDados converte = new ConverteDados();

    public static List<DateTemporada> Extraitemporada(DataSerie dataserie) throws Exception {
        List<DateTemporada> temporadas = new ArrayList<>();
        for (int i = 1; i <= dataserie.totalTemperodas(); i++) {
            String json2 = ConsumoAPI.ObterDados(ENDERECO1 + dataserie.titulo().replace(" ", "+") + "&season=" + i + ENDERECO2 + CHAVE);
            DateTemporada temporada = converte.extrairDados(json2, DateTemporada.class);
            temporadas.add(temporada);
        }

        return temporadas;

    }
}
