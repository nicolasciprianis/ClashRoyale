package Asociacion;

import Agregacion.Carta;

public class Jugador {
    private String nombre;
    private int nivel;
    private boolean tieneClan;
    private int numTrofeos;

    public Jugador(String nombre, int nivel, boolean tieneClan, int numTrofeos) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.tieneClan = tieneClan;
        this.numTrofeos = numTrofeos;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public boolean isTieneClan() {
        return tieneClan;
    }
    public void setTieneClan(boolean tieneClan) {
        this.tieneClan = tieneClan;
    }

    public int getNumTrofeos() {
        return numTrofeos;
    }
    public void setNumTrofeos(int numTrofeos) {
        this.numTrofeos = numTrofeos;
    }

    public void usarCarta(Carta carta) {
        System.out.println(nombre + " uso la carta " + carta.getNombre() + " en batalla");
    }
}
