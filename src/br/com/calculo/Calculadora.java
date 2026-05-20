package br.com.calculo;

import br.com.filme.modelos.Filme;
import br.com.filme.modelos.Serie;
import br.com.filme.modelos.Titulo;

public class Calculadora{
    private int somador;

    public int getSomador() {
        return somador;
    }

    public void inclui(Titulo t){
        somador =  somador + t.getDuracao();
    }





}

