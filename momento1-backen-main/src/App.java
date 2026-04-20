import model.Concierto;
import model.ServicioEventos;

public class App {
    public static void main(String[] args) {

        ServicioEventos s = new ServicioEventos();

        Concierto e1 = new Concierto("Feria de las flores", 100);
        Concierto e2 = new Concierto("Fiesta de Sanpacho", 80);
        Concierto e3 = new Concierto("Fiesta patronales tangui", 50);
        Concierto e4 = new Concierto("Petronio Alvarez", 300);
       
        
        

        s.guardar(e1);
        s.guardar(e2);
        s.guardar(e3);
        s.guardar(e4);
        

       s.mostrar();
    }
}