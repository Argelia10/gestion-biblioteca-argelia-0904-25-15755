package com_argelia_0904_25_15755.gestionbiblioteca.modelo;

public class Libro {

    private String titulo;
    private String autor;
    private int yearPublicacion;

    public Libro(String titulo, String autor, int yearPublicacion) {
        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("Titulo invalido");
        }
        if (autor == null || autor.isEmpty()) {
            throw new IllegalArgumentException("Autor invalido");
        }
        if (yearPublicacion <= 0) {
            throw new IllegalArgumentException("Año invalido");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.yearPublicacion = yearPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getYearPublicacion() {
        return yearPublicacion;
    }

    public boolean esAntiguo() {
        return yearPublicacion < 2000;
    }
}