package atuendos.decorator;

public class ManchaDecorator extends PrendaLavanderiaDecorator {

    public ManchaDecorator(PrendaLavanderiaComponent componente) {
        super(componente);
    }

    @Override
    public String descripcion() {
        return componente.descripcion() + " - MANCHADA";
    }
}