package atuendos.facade;
import atuendos.entity.Cliente;
import atuendos.entity.Empleado;
import atuendos.entity.Prenda;
import atuendos.entity.ServicioAlquiler;
import atuendos.iterator.PrendaIterator;
import atuendos.observer.NotificacionObserver;
import atuendos.observer.Subject;
import atuendos.repository.ClienteRepository;
import atuendos.repository.EmpleadoRepository;
import atuendos.repository.PrendaRepository;
import atuendos.repository.ServicioAlquilerRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlquilerFacade {

    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final PrendaRepository prendaRepository;
    private final ServicioAlquilerRepository alquilerRepository;
    private Subject subject = new Subject();


    public AlquilerFacade(
            ClienteRepository clienteRepository,
            EmpleadoRepository empleadoRepository,
            PrendaRepository prendaRepository,
            ServicioAlquilerRepository alquilerRepository) {

        this.clienteRepository = clienteRepository;
        this.empleadoRepository = empleadoRepository;
        this.prendaRepository = prendaRepository;
        this.alquilerRepository = alquilerRepository;
        subject.agregar(new NotificacionObserver());
    }

    public ServicioAlquiler registrarAlquiler(
            String idCliente,
            String idEmpleado,
            List<String> referencias,
            LocalDate fechaAlquiler) {

        Cliente cliente = clienteRepository.findById(idCliente).orElseThrow();
        Empleado empleado = empleadoRepository.findById(idEmpleado).orElseThrow();

        PrendaIterator iterator = new PrendaIterator(referencias);

        List<Prenda> prendas = new ArrayList<>();

        while(iterator.hasNext()){

            String ref = iterator.next();

            Prenda p = prendaRepository.findById(ref).orElseThrow();

            prendas.add(p);
        }

        ServicioAlquiler servicio = new ServicioAlquiler();
        servicio.setCliente(cliente);
        servicio.setEmpleado(empleado);
        servicio.setPrendas(prendas);
        servicio.setFechaSolicitud(LocalDate.now());
        servicio.setFechaAlquiler(fechaAlquiler);
        subject.notificar("Nuevo alquiler registrado");

        return alquilerRepository.save(servicio);
    }
}