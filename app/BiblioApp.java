package modulo2.biblioteca.app;

import modulo2.biblioteca.modelo.Libro;

//import modulo2.biblioteca.servicio.Biblioteca;

public class BiblioApp {
    public static void main(String[] args) {
        //Biblioteca biblioteca = new Biblioteca();
        //biblioteca.menuPrincipal();
        Libro libro = new Libro("Harry Potter", 2001, "JK Rowling", "12324354535");
        Libro libro2 = new Libro("Harry Potter", 2001, "JK Rowling", "12324354535");

        System.out.println(libro.getEstado());
        System.out.println(libro.getId());
        System.out.println(libro2.getId());
    }
}
