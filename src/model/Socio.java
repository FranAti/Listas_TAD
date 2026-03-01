package model;

import model.Ejemplar;

import java.util.ArrayList;

public class Socio {

        private String nombre;
        private String apellidos;
        private String dni;

        private ArrayList<Ejemplar> ejemplaresPrestados = new ArrayList<>();

        public Socio(String nombre, String apellidos, String dni) {
            this.nombre = nombre;
            this.apellidos = apellidos;
            this.dni = dni;
        }

        public boolean puedePedirPrestamo() {
            return ejemplaresPrestados.size() < 3;
        }

        public void agregarEjemplarPrestado(Ejemplar ejemplar) {
            ejemplaresPrestados.add(ejemplar);
        }

        public void eliminarEjemplarPrestado(Ejemplar ejemplar) {
            ejemplaresPrestados.remove(ejemplar);
        }

        public int obtenerCantidadPrestamos() {
            return ejemplaresPrestados.size();
        }

        public String getDni() {
            return dni;
        }

        public String getNombre() {
            return nombre;
        }

        public String getApellidos() {
            return apellidos;
        }
}

