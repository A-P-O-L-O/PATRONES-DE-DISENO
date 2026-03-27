package atuendos.observer;

import java.util.ArrayList;
import java.util.List;

public class Subject {

    private List<Observer> observers = new ArrayList<>();

    public void agregar(Observer o){
        observers.add(o);
    }

    public void notificar(String mensaje){

        for(Observer o : observers){
            o.actualizar(mensaje);
        }
    }
}
