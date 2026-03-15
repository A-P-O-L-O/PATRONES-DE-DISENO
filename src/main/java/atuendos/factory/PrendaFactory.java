package atuendos.factory;

import atuendos.Enum.TipoPrenda;
import atuendos.entity.Prenda;

public interface PrendaFactory {

    Prenda crearPrenda(TipoPrenda tipo);
}