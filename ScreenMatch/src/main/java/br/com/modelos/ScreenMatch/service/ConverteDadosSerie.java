package br.com.modelos.ScreenMatch.service;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class ConverteDadosSerie implements IConverteDados {
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T extrairDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (JacksonException e){
            throw  new RuntimeException("ERRO ao tentar converter o json" + e.getMessage());
        }

    }
    
}
