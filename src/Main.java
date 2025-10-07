import Agregacion.Carta;
import Agregacion.Mazo;
import Asociacion.Clan;
import Asociacion.Jugador;
import Composicion.Arena;
import Composicion.Torre;

import java.awt.geom.Area;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== ASOCIACION ===");
        Jugador[] jugadores = new Jugador[3];
        jugadores[0] = new Jugador("Sio      " , 14 , true , 8764);
        jugadores[1] = new Jugador("Morrissj2" , 14 , true , 5);
        jugadores[2] = new Jugador("Valemomos" , 10 , true , 4000);

        Clan clan = new Clan("Phantom Thieves" , jugadores);
        clan.infoClan(jugadores);


        System.out.println("\n== AGREGACION ===");
        Mazo mazo = new Mazo();
        Carta[] cartas = new Carta[mazo.getMaxCartas()];
        cartas[0] = new Carta("Duende Lanzadardos" , "Tropa" , "Especial" , 3.00 , 15 );
        cartas[1] = new Carta("Principe Oscuro" , "Tropa" , "Epica" , 4.00 , 14 );
        cartas[2] = new Carta("Espiritu de Hielo" , "Tropa" , "Comun" , 1.00 , 12 );
        cartas[3] = new Carta("Barril de Duendes" , "Hechizo" , "Epica" , 3.00 , 14 );
        cartas[4] = new Carta("Bola de Nieve" , "Hechizo" , "Comun" , 2.00 , 13 );
        cartas[5] = new Carta("Tronco" , "Hechizo" , "Legendario" , 2.00 ,13);
        cartas[6] = new Carta("Cañon" , "Estructura" , "Comun" , 3.00 , 14);
        cartas[7] = new Carta("Montapuercos" , "Tropa" , "Especial" , 4.00 , 14 );

        mazo.promedioCosto(cartas);
        mazo.mostrarMazo(cartas , jugadores);


        System.out.println("\n== COMPOSICION ===");
        Arena arena = new Arena("¡TORTITAS!");
        System.out.println("ARENA: " + arena.getNombre());
        arena.agregarTorres();
        arena.mostrarTorres();


        System.out.println("\n== DEPENDENCIA ===");
        jugadores[0].usarCarta(cartas[0]);
        jugadores[0].usarCarta(cartas[7]);

    }
}