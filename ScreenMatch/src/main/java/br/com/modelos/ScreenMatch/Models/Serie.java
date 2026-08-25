package br.com.modelos.ScreenMatch.Models;


import br.com.modelos.ScreenMatch.service.ConsultaChatGPT;
import br.com.modelos.ScreenMatch.service.ConsultaMyMemory;
import br.com.modelos.ScreenMatch.service.Extraitemporada;
import jakarta.persistence.*;

import javax.naming.Name;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

@Entity
@Table(name = "series")
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_serie")
    private Long id;
    @Column(unique = true)
    private String titulo;
    private Integer totalTemporadas;
    private Double avaliacao;
    @Enumerated(EnumType.STRING)
    private Categoria genero;
    private String atores;
    private String poster;
    private String sinopse;
    // Uma serie tem muitos episdeos
    @OneToMany(mappedBy =  "serie", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private  List<Episodio> episodios = new ArrayList<>();
    @Transient
    private  List<DateTemporada> temporadas = new ArrayList<>();


    public Serie() {
    }



    public Serie(DataSerie dadosSerie) throws Exception{
        this.titulo = dadosSerie.titulo();
        this.totalTemporadas = dadosSerie.totalTemperodas();
        this.avaliacao = OptionalDouble.of(Double.valueOf(dadosSerie.avaliacao())).orElse(0.0);
        this.genero = Categoria.fromSring(dadosSerie.genero().split(",")[0].trim());
        this.atores = dadosSerie.atores();
        this.poster = dadosSerie.poster();
        this.sinopse = ConsultaMyMemory.obtertraducaoMymemory(dadosSerie.sinospe());
        this.temporadas = Extraitemporada.Extraitemporada(dadosSerie);

        episodios = temporadas.stream()
                .flatMap(t -> t.episodeos()
                        .stream()
                        .map(e -> new Episodio(t.NumeroTemperoda(),e)))
                .collect(Collectors.toList());

        episodios.forEach(e -> e.setSerie(this));
    }

    public void apresentarTodosEpisdeos(){
         episodios.forEach(System.out::println);
    }

    public void apresentarTop5detodaserie(){
        episodios.stream()
                .filter(e -> e.getAvaliacao() > 0.0)
                .sorted(Comparator.comparing(Episodio::getAvaliacao).reversed())
                .limit(5).
                forEach(e -> System.out.println(String.format("""
                        NOME DO EPISÓDEO: %s
                        AVALIAÇÃO: %2.f
                        """, e.getTitle(), e.getAvaliacao())));
    }

    public void apresentarTop5decadatemporada(){
        temporadas.stream().forEach(t -> {
            System.out.println("TEMPORADA: " + t.NumeroTemperoda());

            t.episodeos()
                    .stream()
                    .filter(e-> !e.avaliacao().equalsIgnoreCase("N/A"))
                    .sorted(Comparator.comparing((DataEpisodeo e) -> Double.parseDouble(e.avaliacao()))
                            .reversed())
                    .limit(5).  forEach(e -> System.out.println(String.format("""
                        NOME DO EPISÓDEO: %s
                        AVALIAÇÃO: %s
                        """, e.title(), e.avaliacao())));
        });
    }





    // --- GETTERS E SETTERS ---

    public String getTitulo() {
        return titulo;
    }

    public Long getId() {
        return id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getTotalTemporadas() {
        return totalTemporadas;
    }

    public void setTotalTemporadas(Integer totalTemporadas) {
        this.totalTemporadas = totalTemporadas;
    }

    public Double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(Double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public Categoria getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = Categoria.fromSring(genero.split(",")[0].trim());
        ;
    }

    public String getAtores() {
        return atores;
    }

    public void setAtores(String atores) {
        this.atores = atores;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    @Override
    public String toString() {
        return """
                -----------------------------------
                Título: %s
                Gênero: %s
                Avaliação: %.1f
                Total de Temporadas: %d
                Atores: %s
                Poster: %s
                Sinopse: %s
                -----------------------------------""".formatted(
                titulo, genero, avaliacao, totalTemporadas, atores, poster, sinopse);
    }
}