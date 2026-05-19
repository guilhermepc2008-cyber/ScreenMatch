import java.util.Scanner;

public class principal {
   public static void main() {
        Filme meuFilme = new Filme();
        meuFilme.nome = "Rio 2";
        meuFilme.anoDeLancamento = 2022;
        meuFilme.duracao = 120;
        meuFilme.incluido = true;

        meuFilme.exibifichatecnica();

       Scanner leitura = new Scanner(System.in);

       System.out.println("DÍGITE A NOTA DO FILME");

       meuFilme.avalia(leitura.nextInt());

      System.out.println(meuFilme.fazmedia());
       System.out.println("O TOTAL DE AVALIAÇÕES QUE ESSE FILME TEM É: " + meuFilme.retornarTotaldeAvaliacao());

    }
}
