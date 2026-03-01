package controllerr;

import model.*;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Socio socio1 = new Socio("Paco", "Sierras", "325A");
        biblioteca.registrarNuevoSocio(socio1);

        Libro libro1 = new Libro("Las 15 maravillas del mundo muerto", "Anonimo", "6549");
        libro1.agregarNuevoEjemplar(new Ejemplar(1));
        libro1.agregarNuevoEjemplar(new Ejemplar(2));

        biblioteca.registrarNuevoLibro(libro1);

        biblioteca.realizarPrestamo("6549", "325A");

        biblioteca.guardarEnFichero("biblioteca.txt");

        Biblioteca nuevaBiblioteca = new Biblioteca();
        nuevaBiblioteca.cargarDesdeFichero("biblioteca.txt");
    }
}