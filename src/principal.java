import br.com.calculo.Calculadora;
import br.com.calculo.FiltroRecomendacao;
import br.com.filme.modelos.Filme;
import br.com.filme.modelos.Serie;

import java.util.Scanner;

public class principal {
   public static void main() {
        Filme meuFilme = new Filme();
        meuFilme.setNome("Rio 2");
        meuFilme.setAnoDeLancamento(2022);
        meuFilme.setDuracao(120);
        meuFilme.setIncluido(true);


        meuFilme.exibifichatecnica();

       Scanner leitura = new Scanner(System.in);

       System.out.println("DÍGITE A NOTA DO FILME");

       meuFilme.avalia(leitura.nextInt());

      System.out.println(meuFilme.fazmedia());
       System.out.println("O TOTAL DE AVALIAÇÕES QUE ESSE FILME TEM É: " + meuFilme.retornarTotaldeAvaliacao());

       Serie onePiece = new Serie();
       onePiece.setNome("One Piece");
       onePiece.setAnoDeLancamento(1990);
       onePiece.setIncluido(true);
       onePiece.setTemporada(10);
       onePiece.setAtiva(true);
       onePiece.setEpisodioTemporadao(100);
       onePiece.setMinutoEpisodio(25);
       onePiece.avalia(10);
       System.out.println(  onePiece.getDuracao());
       Calculadora calcula = new Calculadora();
       calcula.inclui(meuFilme);
       calcula.inclui(onePiece);
       System.out.println(calcula.getSomador());
       onePiece.ep.setNumero(1);
       onePiece.ep.setClassificacao(5);
       System.out.println(onePiece.ep.getClassificacao());
       Serie Naruto =  new Serie();
       Naruto.ep.setClassificacao(3);
       System.out.println(    Naruto.ep.getClassificacao());
       FiltroRecomendacao filto = new FiltroRecomendacao();
       filto.filtra(onePiece.ep);



    }
}
