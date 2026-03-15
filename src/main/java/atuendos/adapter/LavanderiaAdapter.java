package atuendos.adapter;

import atuendos.entity.Prenda;

public class LavanderiaAdapter implements LavanderiaTarget {

    private LavanderiaExternaService servicioExterno;

    public LavanderiaAdapter(LavanderiaExternaService servicioExterno) {
        this.servicioExterno = servicioExterno;
    }

    @Override
    public void enviarPrenda(Prenda prenda) {
        servicioExterno.enviar(prenda.getReferencia());
    }
}