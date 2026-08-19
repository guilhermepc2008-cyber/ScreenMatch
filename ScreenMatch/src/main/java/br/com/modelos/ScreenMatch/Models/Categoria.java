package br.com.modelos.ScreenMatch.Models;

public enum Categoria {
    AÇÃO("Action"),
    ROMANCE("Romance"),
    COMEDIA("Comedy"),
    DRAMA("Drama"),
    ANIMAÇÃO("Animation"),
    AVENTURA("Aventura"),
    TERROR("Horros"),
    CRIME("Crime");

    private String categoriaOmdb;

    Categoria(String categoriaOmdb) {
        this.categoriaOmdb = categoriaOmdb;
    }

    public static Categoria fromSring(String text) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)) {
                return categoria;
            }
        }

        throw new IllegalArgumentException("NENHUMA CATEGORIA ENCONTRADA");

    }


}
