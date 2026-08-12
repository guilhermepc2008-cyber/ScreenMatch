package br.com.modelos.ScreenMatch.service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

public class ConsultaChatGPT {

    public static String obterTraducap(String txt) {
        // Pega a chave da sua variável APICHAT
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ResponseCreateParams params = ResponseCreateParams.builder()
                .input("Traduza para o português esse texto: " + txt)
                .model("gpt-4o-mini") // Use gpt-4o-mini (o gpt-5.6 é apenas um exemplo visual da doc)
                .build();

        Response response = client.responses().create(params);

        // Retorna o texto traduzido como String em vez de imprimir no console
        return response.output().stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.content().stream())
                .flatMap(content -> content.outputText().stream())
                .map(outputText -> outputText.text())
                .findFirst()
                .orElse("");
    }
}