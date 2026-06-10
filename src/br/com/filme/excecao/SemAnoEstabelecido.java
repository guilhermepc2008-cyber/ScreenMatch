package br.com.filme.excecao;

public class SemAnoEstabelecido extends RuntimeException {
    private String mensagem;
    public SemAnoEstabelecido(String message) {
        this.mensagem = message;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
