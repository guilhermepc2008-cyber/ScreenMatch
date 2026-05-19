public class Filme {
    String nome;
    int anoDeLancamento;
    boolean incluido;
    double somaDasAva;
    int totalavaliacao = 0;
    int duracao;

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
}
