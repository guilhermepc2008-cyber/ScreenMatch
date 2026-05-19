public class Filme {
    String nome;
    int anoDeLancamento;
    boolean incluido;
    int duracao;
    private double somaDasAva;
    private int totalavaliacao = 0;

    void exibifichatecnica(){
        System.out.println("Nome do Filme " +nome);
        System.out.println("ANo de lançamento: "+anoDeLancamento);
    }
    void avalia(double notas){
        somaDasAva += notas;
        totalavaliacao++;
    }

    double fazmedia(){
        return somaDasAva/totalavaliacao;
    }

    int retornarTotaldeAvaliacao(){
       return totalavaliacao;
    }


}
