package br.com.modelos.ScreenMatch.service;

public interface IConverteDados {
    <T> T extrairDados(String json, Class<T> classe);
}
