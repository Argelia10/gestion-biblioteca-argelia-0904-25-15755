package com_argelia_0904_25_15755.gestionbiblioteca.app;

import com_argelia_0904_25_15755.gestionbiblioteca.modelo.Libro;
import com_argelia_0904_25_15755.gestionbiblioteca.servicio.Biblioteca;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro("Don Quijote", "Cervantes", 1605));
        biblioteca.agregarLibro(new Libro("1984", "Orwell", 1949));
        biblioteca.agregarLibro(new Libro("Clean Code", "Robert Martin", 2008));

        try {
            biblioteca.agregarLibro(new Libro("", "Autor", -1));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Lista de libros:");
        for (Libro libro : biblioteca.obtenerLibros()) {
            System.out.println(libro.getTitulo() + " - " + libro.getAutor());
        }

        Libro encontrado = biblioteca.buscarPorTitulo("1984");

        if (encontrado != null) {
            System.out.println("Libro encontrado: " + encontrado.getTitulo());
        } else {
            System.out.println("Libro no encontrado");
        }
    }
}