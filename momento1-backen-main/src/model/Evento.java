package model;

public abstract class Evento {
    public String nombre;
    public double precio;

    public Evento(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract void mostrar();
}