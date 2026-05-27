package br.com.filme.modelos;

public class Serie extends Titulo {
    private int temporada;
    private boolean ativa;
    private int episodioTemporadao;
    private int minutoEpisodio;
    public Episodio ep = new Episodio();

    public Serie(String nome, int anoDeLancamento) {
        super(nome, anoDeLancamento);
    }

    public int getTemporada() {
        return temporada;
    }

    public void setTemporada(int temporada) {
        this.temporada = temporada;
    }

    public int getEpisodioTemporadao() {
        return episodioTemporadao;
    }

    public void setEpisodioTemporadao(int episodioTemporadao) {
        this.episodioTemporadao = episodioTemporadao;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public int getMinutoEpisodio() {
        return minutoEpisodio;
    }

    public void setMinutoEpisodio(int minutoEpisodio) {
        this.minutoEpisodio = minutoEpisodio;
    }

    @Override
    public int getDuracao() {
        return temporada * episodioTemporadao * minutoEpisodio;
    }

    @Override
    public String toString() {
        return "NOME: " + getNome() + " " +
                "ANO DE LANÇAMENTO:" + getAnoDeLancamento();
    }
}
