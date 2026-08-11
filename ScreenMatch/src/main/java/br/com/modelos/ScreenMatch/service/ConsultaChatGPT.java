package br.com.modelos.ScreenMatch.service;

import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;

public class ConsultaChatGPT {
    public static String obterTraducap(String txt) {
        OpenAiService service = new OpenAiService();

        CompletionRequest request = CompletionRequest.builder()
                .model("gpt-3.5-turbo-instruct")

    }
}
