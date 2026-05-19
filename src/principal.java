import br.com.filme.modelos.Filme;

import java.util.Scanner;

public class principal {
   public static void main() {
        Filme meuFilme = new Filme();
        meuFilme.setNome("Rio 2");
        meuFilme.setAnoDeLancamento(2022);
        meuFilme.setDuracao(120);


        meuFilme.exibifichatecnica();

       Scanner leitura = new Scanner(System.in);

       System.out.println("DÍGITE A NOTA DO FILME");

       meuFilme.avalia(leitura.nextInt());

      System.out.println(meuFilme.fazmedia());
       System.out.println("O TOTAL DE AVALIAÇÕES QUE ESSE FILME TEM É: " + meuFilme.retornarTotaldeAvaliacao());

    }
}
