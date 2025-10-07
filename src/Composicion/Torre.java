package Composicion;

public class Torre {
    private String tipoTorre;
    private int salud;
    private int nivel;
    private boolean esDeRey;

    public boolean isEsDeRey() {
        return esDeRey;
    }
    public void setEsDeRey(boolean esDeRey) {
        this.esDeRey = esDeRey;
    }

    public String getTipoTorre() {
        return tipoTorre;
    }

    public int getSalud() {
        return salud;
    }

    public Torre asignarTorres(boolean esDeRey) {
        if (!esDeRey) {
            this.tipoTorre = "Torre de Coronas";
            this.salud = 3052;
            this.esDeRey = false;
        } else {
            this.tipoTorre = "Torre de Rey";
            this.salud = 4824;
            this.esDeRey = true;
        }
        return this;
    }
}
