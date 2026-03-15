package atuendos.decorator;

public class PrendaLavanderiaBase implements PrendaLavanderiaComponent {

    @Override
    public String descripcion() {
        return "Prenda normal";
    }
}