package controllerr;

import model.*;

import java.util.ArrayList;
import java.io.*;

public class Biblioteca {

    private ArrayList<Socio> listaSocios = new ArrayList<>();
    private ArrayList<Libro> listaLibros = new ArrayList<>();

    public void registrarNuevoSocio(Socio socio) {
        listaSocios.add(socio);
    }

    public void registrarNuevoLibro(Libro libro) {
        listaLibros.add(libro);
    }

    public void realizarPrestamo(String isbnLibro, String dniSocio) {

        Libro libroEncontrado = null;
        Socio socioEncontrado = null;

        for (Libro libro : listaLibros) {
            if (libro.getIsbn().equals(isbnLibro)) {
                libroEncontrado = libro;
                break;
            }
        }

        for (Socio socio : listaSocios) {
            if (socio.getDni().equals(dniSocio)) {
                socioEncontrado = socio;
                break;
            }
        }

        if (libroEncontrado == null || socioEncontrado == null) {
            System.out.println("Libro o socio no encontrado");
            return;
        }

        if (!socioEncontrado.puedePedirPrestamo()) {
            System.out.println("El socio ya tiene 3 libros");
            return;
        }

        Ejemplar ejemplarDisponible = libroEncontrado.buscarEjemplarDisponible();

        if (ejemplarDisponible == null) {
            System.out.println("No hay ejemplares");
            return;
        }

        ejemplarDisponible.registrarPrestamo(socioEncontrado);
        socioEncontrado.agregarEjemplarPrestado(ejemplarDisponible);

        System.out.println("Préstamo realizado");
    }

    public void realizarDevolucion(int identificadorEjemplar, String dniSocio) {

        for (Libro libro : listaLibros) {
            for (Ejemplar ejemplar : libro.getListaEjemplares()) {

                if (ejemplar.getIdentificadorEjemplar() == identificadorEjemplar &&
                        ejemplar.getSocioQueLoTiene() != null &&
                        ejemplar.getSocioQueLoTiene().getDni().equals(dniSocio)) {

                    ejemplar.getSocioQueLoTiene()
                            .eliminarEjemplarPrestado(ejemplar);

                    ejemplar.registrarDevolucion();

                    System.out.println("Devolución realizada");
                    return;
                }
            }
        }

        System.out.println("No se pudo realizar devolución");
    }

    public void guardarEnFichero(String nombreFichero) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreFichero))) {

            for (Socio socio : listaSocios) {
                writer.write("SOCIO;" + socio.getDni() + ";" +
                        socio.getNombre() + ";" +
                        socio.getApellidos());
                writer.newLine();
            }

            for (Libro libro : listaLibros) {
                writer.write("LIBRO;" + libro.getIsbn() + ";" +
                        libro.getTitulo() + ";" +
                        libro.getAutor());
                writer.newLine();

                for (Ejemplar ejemplar : libro.getListaEjemplares()) {

                    String dni = "null";
                    if (ejemplar.getSocioQueLoTiene() != null) {
                        dni = ejemplar.getSocioQueLoTiene().getDni();
                    }

                    writer.write("EJEMPLAR;" +
                            libro.getIsbn() + ";" +
                            ejemplar.getIdentificadorEjemplar() + ";" +
                            ejemplar.isEstaPrestado() + ";" +
                            dni);

                    writer.newLine();
                }
            }

            System.out.println("Datos guardados");

        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    public void cargarDesdeFichero(String nombreFichero) {

        try (BufferedReader reader = new BufferedReader(new FileReader(nombreFichero))) {

            listaSocios.clear();
            listaLibros.clear();

            String linea;

            while ((linea = reader.readLine()) != null) {

                String[] partes = linea.split(";");

                if (partes[0].equals("SOCIO")) {

                    Socio socio = new Socio(partes[2], partes[3], partes[1]);
                    listaSocios.add(socio);
                }

                if (partes[0].equals("LIBRO")) {

                    Libro libro = new Libro(partes[2], partes[3], partes[1]);
                    listaLibros.add(libro);
                }

                if (partes[0].equals("EJEMPLAR")) {

                    String isbn = partes[1];
                    int idEjemplar = Integer.parseInt(partes[2]);
                    boolean estaPrestado = Boolean.parseBoolean(partes[3]);
                    String dniSocio = partes[4];

                    for (Libro libro : listaLibros) {
                        if (libro.getIsbn().equals(isbn)) {

                            Ejemplar ejemplar = new Ejemplar(idEjemplar);

                            if (estaPrestado && !dniSocio.equals("null")) {

                                for (Socio socio : listaSocios) {
                                    if (socio.getDni().equals(dniSocio)) {

                                        ejemplar.registrarPrestamo(socio);
                                        socio.agregarEjemplarPrestado(ejemplar);
                                    }
                                }
                            }

                            libro.agregarNuevoEjemplar(ejemplar);
                        }
                    }
                }
            }

            System.out.println("Datos cargados");

        } catch (IOException e) {
            System.out.println("Error");
        }
    }
}