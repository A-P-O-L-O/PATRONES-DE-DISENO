package atuendos.observer;

public class NotificacionObserver implements Observer {

    @Override
    public void actualizar(String mensaje) {
        System.out.println("NOTIFICACION: " + mensaje);
    }
}