package br.com.modelos.ScreenMatch.Models;

public enum Categoria {
    AÇÃO("Action", "Ação"),
    ROMANCE("Romance", "Romance"),
    COMEDIA("Comedy", "Comédia"),
    DRAMA("Drama", "Drama"),
    ANIMAÇÃO("Animation", "Animação"),
    AVENTURA("Aventura", "Aventura"),
    TERROR("Horros", "Terror"),
    CRIME("Crime", "Crime");

    private String categoriaOmdb;
    private String categoriaport;

    Categoria(String categoriaOmdb, String categoriaport) {
        this.categoriaOmdb = categoriaOmdb;
        this.categoriaport = categoriaport;
    }

    public static Categoria fromSring(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)) {
                return categoria;
            }
        }

        throw new IllegalArgumentException("NENHUMA CATEGORIA ENCONTRADA");

    }

    public static Categoria encontrarENum(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaport.equalsIgnoreCase(text)) {
                return categoria;
            }
        }

        throw new IllegalArgumentException("NENHUMA CATEGORIA ENCONTRADA");

    }


}
