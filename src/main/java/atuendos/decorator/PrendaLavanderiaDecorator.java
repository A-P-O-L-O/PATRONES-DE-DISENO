package atuendos.decorator;

public abstract class PrendaLavanderiaDecorator implements PrendaLavanderiaComponent {

    protected PrendaLavanderiaComponent componente;

    public PrendaLavanderiaDecorator(PrendaLavanderiaComponent componente) {
        this.componente = componente;
    }
}