import br.com.calculo.Calculadora;
import br.com.calculo.FiltroRecomendacao;
import br.com.filme.modelos.Filme;
import br.com.filme.modelos.Serie;

import java.util.ArrayList;
import java.util.Scanner;

public class principal {
   public static void main(String[] args) {
        Filme meuFilme = new Filme("O Mundo Mágico");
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

       var OmundoMágico = new Filme("O mundo mágico");
       OmundoMágico.setDuracao(200);
       OmundoMágico.setAnoDeLancamento(2026);
       OmundoMágico.avalia(10);

       ArrayList<Filme> listadeFilmes = new ArrayList<>();
       listadeFilmes.add(OmundoMágico);
       listadeFilmes.add(meuFilme);
       System.out.println(listadeFilmes.get(0).getNome());
       System.out.println("O TAMANHO DA NOSSA LISTA É: " + listadeFilmes.size());
       System.out.println(listadeFilmes);


    }
}
