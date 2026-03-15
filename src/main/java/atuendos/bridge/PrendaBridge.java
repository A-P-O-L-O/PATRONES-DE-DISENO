package atuendos.bridge;

public class PrendaBridge {

    protected EstadoPrenda estado;

    public PrendaBridge(EstadoPrenda estado) {
        this.estado = estado;
    }

    public void mostrarEstado() {
        System.out.println("Estado actual: " + estado.estado());
    }
}