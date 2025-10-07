package Agregacion;

public class Carta {
    private String nombre;
    private String tipo;
    private String calidad;
    private double costo;
    private int nivel;

    public Carta( String nombre, String tipo, String calidad, double costo, int nivel) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.calidad = calidad;
        this.costo = costo;
        this.nivel = nivel;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCalidad() {
        return calidad;
    }
    public void setCalidad(String calidad) {
        this.calidad = calidad;
    }

    public double getCosto() {
        return costo;
    }
    public void setCosto(double costo) {
        this.costo = costo;
    }

    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
}

