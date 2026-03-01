package model;

import model.Ejemplar;

import java.util.ArrayList;

public class Libro {

    private String titulo;
    private String autor;
    private String isbn;

    private ArrayList<Ejemplar> listaEjemplares = new ArrayList<>();

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public void agregarNuevoEjemplar(Ejemplar ejemplar) {
        listaEjemplares.add(ejemplar);
    }

    public Ejemplar buscarEjemplarDisponible() {
        for (Ejemplar ejemplar : listaEjemplares) {
            if (ejemplar.estaDisponible()) {
                return ejemplar;
            }
        }
        return null;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public ArrayList<Ejemplar> getListaEjemplares() {
        return listaEjemplares;
    }
}