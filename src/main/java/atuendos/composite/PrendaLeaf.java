package atuendos.composite;

import atuendos.entity.Prenda;

public class PrendaLeaf implements AlquilerComponent {

    private Prenda prenda;

    public PrendaLeaf(Prenda prenda) {
        this.prenda = prenda;
    }

    @Override
    public double calcularCosto() {
        return prenda.getValorAlquiler();
    }
}
