package model;

import model.Socio;

public class Ejemplar {

    private int identificadorEjemplar;
    private boolean estaPrestado;
    private Socio socioQueLoTiene;

    public Ejemplar(int identificadorEjemplar) {
        this.identificadorEjemplar = identificadorEjemplar;
        this.estaPrestado = false;
    }

    public boolean estaDisponible() {
        return !estaPrestado;
    }

    public void registrarPrestamo(Socio socio) {
        this.estaPrestado = true;
        this.socioQueLoTiene = socio;
    }

    public void registrarDevolucion() {
        this.estaPrestado = false;
        this.socioQueLoTiene = null;
    }

    public int getIdentificadorEjemplar() {
        return identificadorEjemplar;
    }

    public Socio getSocioQueLoTiene() {
        return socioQueLoTiene;
    }

    public boolean isEstaPrestado() {
        return estaPrestado;
    }
}