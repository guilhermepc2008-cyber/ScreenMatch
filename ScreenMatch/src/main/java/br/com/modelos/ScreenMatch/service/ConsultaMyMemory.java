package br.com.modelos.ScreenMatch.service;

import br.com.modelos.ScreenMatch.Models.Dadosresponse;

import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class ConsultaMyMemory  {
    private static final String CHAVE = "https://api.mymemory.translated.net/get?q=";
    private static ConverteDados converte = new ConverteDados();

    public static String obtertraducaoMymemory(String txt) throws Exception{
        String textocodificado = URLEncoder.encode(txt, StandardCharsets.UTF_8);
        String langpair = URLEncoder.encode("en|pt-br");
        String endereco = CHAVE + textocodificado + "&langpair=" + langpair;
        String json = ConsumoAPI.ObterDados(endereco);
        Dadosresponse resposta = converte.extrairDados(json, Dadosresponse.class);
        return resposta.response().textotraduzido();
    }

}
