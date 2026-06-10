package br.com.filme.excecao;

public class AnoInvalido extends RuntimeException {
    private String m;
    public AnoInvalido(String s) {
        this.m = s;
    }

    @Override
    public String getMessage() {
        return this.m;
    }
}
