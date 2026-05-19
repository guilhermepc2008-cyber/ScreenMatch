package br.com.filme.modelos;

public class Filme {
    String nome;
    int anoDeLancamento;
    boolean incluido;
    int duracao;
    private double somaDasAva;
    private int totalavaliacao = 0;

   public void exibifichatecnica(){
        System.out.println("Nome do br.com.filme.modelos.Filme " +nome);
        System.out.println("ANo de lançamento: "+anoDeLancamento);
    }
  public  void avalia(double notas){
        somaDasAva += notas;
        totalavaliacao++;
    }

   public double fazmedia(){
        return somaDasAva/totalavaliacao;
    }

   public int retornarTotaldeAvaliacao(){
       return totalavaliacao;
    }

    public void setNome(String nome){
       nome = nome;
    }

    public void setAnoDeLancamento(int an){
       anoDeLancamento = an;
    }

    public void setDuracao(int du){
       duracao = du;
    }


}
