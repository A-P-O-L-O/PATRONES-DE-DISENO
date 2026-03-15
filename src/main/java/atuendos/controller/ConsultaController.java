package atuendos.controller;
import atuendos.entity.ServicioAlquiler;
import atuendos.service.AlquilerService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final AlquilerService service;

    public ConsultaController(AlquilerService service) {
        this.service = service;
    }

    @GetMapping("/alquiler/{numero}")
    public ServicioAlquiler buscar(@PathVariable Long numero){
        return service.buscar(numero);
    }

    @GetMapping("/fecha/{fecha}")
    public List<ServicioAlquiler> buscarFecha(@PathVariable String fecha){
        return service.buscarPorFecha(LocalDate.parse(fecha));
    }
}