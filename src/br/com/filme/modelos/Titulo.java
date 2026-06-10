package br.com.filme.modelos;

import br.com.filme.excecao.AnoInvalido;
import br.com.filme.excecao.SemAnoEstabelecido;
import com.google.gson.annotations.SerializedName;

public class Titulo implements  Comparable<Titulo>{

    private String nome;
    private int anoDeLancamento;
    boolean incluido;
    private int duracao;
    private double somaDasAva;
    private int totalavaliacao = 0;

    public Titulo(String nome, int anoDeLancamento) {
        this.nome = nome;
        this.anoDeLancamento = anoDeLancamento;
    }

    public Titulo(ombd Omdb) {
        this.nome = Omdb.title();
        if(Omdb.year() == null || Omdb.year().length() > 4){
            throw new AnoInvalido("O ANO É INVÁLIDO");
        } else {
            this.anoDeLancamento = Integer.valueOf(Omdb.year());
        }
        if(Omdb.runtime().equalsIgnoreCase("N/A")){
            throw new SemAnoEstabelecido("O SISTEMA ESTA PASSANDO UM TEMPO QUE NÃO EXISTE");
        }
        else {
        this.duracao = Integer.valueOf(Omdb.runtime().substring(0,2));
        }
    }

    public void exibifichatecnica(){
        System.out.println("Nome do filme é " + nome);
        System.out.println("ANo de lançamento: "+ anoDeLancamento);
        if(incluido == true){
            System.out.println("ESSE FILME ESTA CONTIDO NO PLANO");
            return;
        }
        System.out.println("ESSE FILME NÃO ESTA CONTIDO NO PLANO");

    }
    public  void avalia(double notas){
        somaDasAva += notas;
        totalavaliacao++;
    }

    public double getSomaDasAva() {
        return somaDasAva;
    }

    public double fazmedia(){
        return somaDasAva/totalavaliacao;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public int retornarTotaldeAvaliacao(){
        return totalavaliacao;
    }

    public void setNome(String nomes){
        nome = nomes;
    }

    public void setAnoDeLancamento(int an){
        anoDeLancamento = an;
    }

    public void setDuracao(int du){
        duracao = du;
    }

    public void setIncluido(boolean incluido) {
        this.incluido = incluido;
    }

    public int getDuracao() {
        return duracao;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Titulo{" +
                "anoDeLancamento=" + anoDeLancamento +
                ", nome='" + nome + '\'' +
                '}';
    }

    @Override
    public int compareTo(Titulo o) {
        return this.getNome().compareTo(o.getNome());
    }
}
