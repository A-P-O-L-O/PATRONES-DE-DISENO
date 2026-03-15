package atuendos.facade;
import atuendos.entity.Cliente;
import atuendos.entity.Empleado;
import atuendos.entity.Prenda;
import atuendos.entity.ServicioAlquiler;
import atuendos.repository.ClienteRepository;
import atuendos.repository.EmpleadoRepository;
import atuendos.repository.PrendaRepository;
import atuendos.repository.ServicioAlquilerRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AlquilerFacade {

    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final PrendaRepository prendaRepository;
    private final ServicioAlquilerRepository alquilerRepository;

    public AlquilerFacade(
            ClienteRepository clienteRepository,
            EmpleadoRepository empleadoRepository,
            PrendaRepository prendaRepository,
            ServicioAlquilerRepository alquilerRepository) {

        this.clienteRepository = clienteRepository;
        this.empleadoRepository = empleadoRepository;
        this.prendaRepository = prendaRepository;
        this.alquilerRepository = alquilerRepository;
    }

    public ServicioAlquiler registrarAlquiler(
            String idCliente,
            String idEmpleado,
            List<String> referencias,
            LocalDate fechaAlquiler) {

        Cliente cliente = clienteRepository.findById(idCliente).orElseThrow();
        Empleado empleado = empleadoRepository.findById(idEmpleado).orElseThrow();

        List<Prenda> prendas = prendaRepository.findAllById(referencias);

        ServicioAlquiler servicio = new ServicioAlquiler();
        servicio.setCliente(cliente);
        servicio.setEmpleado(empleado);
        servicio.setPrendas(prendas);
        servicio.setFechaSolicitud(LocalDate.now());
        servicio.setFechaAlquiler(fechaAlquiler);

        return alquilerRepository.save(servicio);
    }
}