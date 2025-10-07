package Asociacion;

public class Clan {
    private String nombre;
    private final int MAX_JUGADORES = 50;
    private Jugador[] jugadores;

    public Clan(String nombre, Jugador[] jugadores) {
        this.nombre = nombre;
        this.jugadores = jugadores;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }
    public void setJugadores(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }

    public int getMaxJugadores() {
        return MAX_JUGADORES;
    }

    public void infoClan(Jugador[] jugadores){
        System.out.println("Clan: " + nombre);
        System.out.println("Jugadores:");
        for ( int i = 0 ; i < jugadores.length ; i++){
            System.out.println("Nombre: " +jugadores[i].getNombre() + " \tNivel: " +  jugadores[i].getNivel() + " \t Numero Trofeos: " + jugadores[i].getNumTrofeos());
        }
    }
}
