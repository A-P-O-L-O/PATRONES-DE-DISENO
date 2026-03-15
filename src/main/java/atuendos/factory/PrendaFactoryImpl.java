package atuendos.factory;

import atuendos.Enum.TipoPrenda;
import atuendos.entity.Disfraz;
import atuendos.entity.Prenda;
import atuendos.entity.TrajeCaballero;
import atuendos.entity.VestidoDama;
import org.springframework.stereotype.Component;

import static atuendos.Enum.TipoPrenda.DISFRAZ;

@Component
public class PrendaFactoryImpl implements PrendaFactory {

    @Override
    public Prenda crearPrenda(TipoPrenda tipo) {

        return switch (tipo) {
            case VESTIDO_DAMA -> new VestidoDama();
            case TRAJE_CABALLERO -> new TrajeCaballero();
            case DISFRAZ -> new Disfraz();
        };
    }
}