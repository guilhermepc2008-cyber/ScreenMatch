package br.com.filme.modelos;

import br.com.calculo.Classificação;

public class Filme extends Titulo implements Classificação {
  private String diretor;
  private  int qtdEstrela;

  public Filme(String nome, int anoDeLancamento) {
    super(nome, anoDeLancamento);
  }


  public String getDiretor() {
    return diretor;
  }

  public void setDiretor(String diretor) {
    this.diretor = diretor;
  }


  @Override
  public void setClassificacao(int valor) {
    qtdEstrela = valor;
  }

  @Override
  public int getClassificacao() {
    return qtdEstrela;
  }

  @Override
  public String toString() {
    return "Filme " + this.getNome() + " (" + this.getAnoDeLancamento() + ")";
  }
}


