import br.com.filme.modelos.Filme;
import br.com.filme.modelos.Serie;
import br.com.filme.modelos.Titulo;

import java.util.*;

public class p2 {
    public static void main() {
        Filme meuFilme = new Filme("Rio 2", 2022);
        meuFilme.avalia(9);
        var OmundoMágico = new Filme("O mundo mágico", 2026);
        OmundoMágico.avalia(10);
        Serie Naruto = new Serie("Naruto", 1800);
        Naruto.avalia(8);
        Serie onePiece = new Serie("One Piece", 1990);
        onePiece.avalia(10);
        List<Titulo> listadeFilmes = new ArrayList<>();
        listadeFilmes.add(OmundoMágico);
        listadeFilmes.add(meuFilme);
        listadeFilmes.add(onePiece);

        for (Titulo item : listadeFilmes) {
            System.out.println("NOME: " + item.getNome());
            if (item instanceof Filme filme) {
                System.out.println(" CLASSIFICAÇÃO: " + filme.getSomaDasAva());
            } else if (item instanceof Serie seria) {
                System.out.println(" CLASSIFICAÇÃO: " + seria.getSomaDasAva());
            }
        }

        ArrayList<String> autores = new ArrayList<>();
        autores.add("Zruce Wane");
        autores.add("Harry kane");
        autores.add("Miller Harould");
        System.out.println(autores);
        Collections.sort(autores);
        System.out.println(autores);
        Collections.sort(listadeFilmes);
        System.out.println(listadeFilmes);
        System.out.println("COMPARAÇÃO FEITA POR  ANO");
        listadeFilmes.sort(Comparator.comparing(Titulo::getAnoDeLancamento).reversed());
        System.out.println(listadeFilmes);




    }
}
