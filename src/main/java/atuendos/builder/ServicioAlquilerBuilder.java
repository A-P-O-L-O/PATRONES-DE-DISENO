package atuendos.builder;
import atuendos.entity.Cliente;
import atuendos.entity.Empleado;
import atuendos.entity.Prenda;
import atuendos.entity.ServicioAlquiler;

import java.time.LocalDate;
import java.util.List;

public class ServicioAlquilerBuilder {

    private ServicioAlquiler servicio;

    public ServicioAlquilerBuilder() {
        servicio = new ServicioAlquiler();
    }

    public ServicioAlquilerBuilder cliente(Cliente cliente) {
        servicio.setCliente(cliente);
        return this;
    }

    public ServicioAlquilerBuilder empleado(Empleado empleado) {
        servicio.setEmpleado(empleado);
        return this;
    }

    public ServicioAlquilerBuilder prendas(List<Prenda> prendas) {
        servicio.setPrendas(prendas);
        return this;
    }

    public ServicioAlquilerBuilder fechaAlquiler(LocalDate fecha) {
        servicio.setFechaAlquiler(fecha);
        return this;
    }

    public ServicioAlquiler build() {
        servicio.setFechaSolicitud(LocalDate.now());
        return servicio;
    }
}