package br.com.filme.modelos;

import br.com.calculo.Classificação;

public class Filme extends Titulo implements Classificação {
  private String diretor;

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }


    @Override
    public int getClassificacao() {
        return 0;
    }
}
