package atuendos.command;

import atuendos.service.LavanderiaService;

public class EnviarLavanderiaCommand implements Command {

    private LavanderiaService service;
    private int cantidad;

    public EnviarLavanderiaCommand(LavanderiaService service, int cantidad) {
        this.service = service;
        this.cantidad = cantidad;
    }

    @Override
    public void ejecutar() {
        service.enviarLavanderia(cantidad);
    }
}