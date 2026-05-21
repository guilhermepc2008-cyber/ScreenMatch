package br.com.calculo;

public class FiltroRecomendacao {
    private String recomendacao;

    public void filtra(Classificação classificacao
    ){
        if(classificacao.getClassificacao() >= 4){
            System.out.println("Esse filme é bom");
            return;
        }
        System.out.println("Esse Filme é ruim");

    }
}
