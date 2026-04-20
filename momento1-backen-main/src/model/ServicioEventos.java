package model;

import java.util.ArrayList;


public class ServicioEventos implements Operaciones {

    ArrayList<Evento> lista = new ArrayList<>();

    @Override
    public void guardar(Evento e) {
        lista.add(e);
    }

    public void mostrar() {
        for (Evento e : lista) {
            e.mostrar();
        }
    }
}