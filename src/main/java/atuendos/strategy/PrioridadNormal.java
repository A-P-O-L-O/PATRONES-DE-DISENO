package atuendos.strategy;

import atuendos.entity.Prenda;

public class PrioridadNormal implements PrioridadStrategy {

    @Override
    public int calcularPrioridad(Prenda prenda) {
        return 1;
    }
}