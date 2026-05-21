package br.com.filme.modelos;

import br.com.calculo.Classificação;

public class Episodio  implements Classificação {
    private int numero;
    private String NomeEpisodio;
    private  int qtdEstrela;



    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNomeEpisodio() {
        return NomeEpisodio;
    }

    public void setNomeEpisodio(String nomeEpisodio) {
        NomeEpisodio = nomeEpisodio;
    }


    @Override
    public void setClassificacao(int valor) {
        qtdEstrela = valor;
    }

    @Override
    public int getClassificacao() {
        return qtdEstrela;
    }


}
