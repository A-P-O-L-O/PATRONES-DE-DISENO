package atuendos.decorator;

public class PrioridadDecorator extends PrendaLavanderiaDecorator {

    public PrioridadDecorator(PrendaLavanderiaComponent componente) {
        super(componente);
    }

    @Override
    public String descripcion() {
        return componente.descripcion() + " - PRIORIDAD";
    }
}