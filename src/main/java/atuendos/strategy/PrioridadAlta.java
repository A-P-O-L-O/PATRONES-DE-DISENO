package atuendos.strategy;

import atuendos.entity.Prenda;

public class PrioridadAlta implements PrioridadStrategy {

    @Override
    public int calcularPrioridad(Prenda prenda) {
        return 10;
    }
}
