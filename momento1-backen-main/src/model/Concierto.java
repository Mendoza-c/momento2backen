package model;

public class Concierto extends Evento {

    public Concierto(String nombre, double precio) {
        super(nombre, precio);
    }

    public void mostrar() {
        System.out.println("Concierto: " + nombre + " Precio: " + precio);
    }
}