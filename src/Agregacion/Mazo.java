package Agregacion;

import Asociacion.Jugador;

public class Mazo {
    private Carta[] cartas;
    private final int MAX_CARTAS = 8;
    private double costoDeMazo;
    private Jugador[] jugadores;

    public Mazo() {
    }

    public void promedioCosto(Carta[] cartas){
        double promedio;
        double sumaTotal = 0;

        for(int i = 0; i < MAX_CARTAS ; i++){
            sumaTotal += cartas[i].getCosto();
        }
        promedio = sumaTotal / MAX_CARTAS;
        this.costoDeMazo = promedio;
    }

    public int getMaxCartas() {
        return MAX_CARTAS;
    }

    public void mostrarMazo(Carta[] cartas , Jugador[] jugadores){
        System.out.println("MAZO DE: " + jugadores[0].getNombre());
        for(int i = 0; i < MAX_CARTAS ; i++){
            System.out.print(cartas[i].getNombre() + " || ");
        }
        System.out.println();
        System.out.println( "Costo del Mazo : " + costoDeMazo);
    }
}
