package Composicion;

import Asociacion.Jugador;

public class Arena {
    private String nombre;
    private final Torre[] torres = new Torre[3];

    public Arena(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarTorres() {
        torres[0] = new Torre().asignarTorres(true);
        torres[1] = new Torre().asignarTorres(false);
        torres[2] = new Torre().asignarTorres(false);
    }

    public void mostrarTorres() {
        for (Torre torre : torres) {
            System.out.println(torre.getTipoTorre() + " | Salud: " + torre.getSalud());
        }
    }
}
