package br.com.modelos.ScreenMatch.models.entity;

import br.com.modelos.ScreenMatch.models.dto.DataEpisodeo;
import jakarta.persistence.*;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity
public class Episodio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_episodeo;
    private Integer numerotemporada;
    private String title;
    private Integer numeroEpisodeo;
    private double avaliacao;
    private LocalDate dataLancamento;
    @Transient
    private DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    //    Muitos episodeos para uma serie
    @ManyToOne
    @JoinColumn(name = "id_serie")
    private Serie serie;

    public Episodio() {

    }





    public Long getId_episodeo() {
        return id_episodeo;
    }

    public void setId_episodeo(Long id_episodeo) {
        this.id_episodeo = id_episodeo;
    }

    public Serie getSerie() {
        return serie;
    }

    public Episodio(Integer integer, DataEpisodeo d) {
        this.numerotemporada = integer;
        this.title = d.title();
        this.numeroEpisodeo = d.NumeroEpisodeo();
        try {
            this.avaliacao = Double.parseDouble(d.avaliacao());
        } catch (NumberFormatException e) {
            this.avaliacao = 0;
        }

        try {
            this.dataLancamento = LocalDate.parse(d.DataLancamento());
        } catch (DateTimeException e) {
            this.dataLancamento = null;
        }


    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public Integer getNumerotemporada() {
        return numerotemporada;
    }

    public void setNumerotemporada(Integer numerotemporada) {
        this.numerotemporada = numerotemporada;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getNumeroEpisodeo() {
        return numeroEpisodeo;
    }

    public void setNumeroEpisodeo(Integer numeroEpisodeo) {
        numeroEpisodeo = numeroEpisodeo;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        dataLancamento = dataLancamento;
    }

    @Override
    public String toString() {
        return String.format("Temporada %02d | Episódio %02d - %-25s | Avaliação: %.1f | Lançamento: %s",
                numerotemporada,
                numeroEpisodeo,
                "\"" + title + "\"",
                avaliacao,
               dataLancamento);
    }
}
