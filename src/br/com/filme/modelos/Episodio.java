package br.com.filme.modelos;

public class Episodio {
    private int numero;
    private String NomeEpisodio;
    private Serie seria;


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

    public Serie getSeria() {
        return seria;
    }

    public void setSeria(Serie seria) {
        this.seria = seria;
    }
}
