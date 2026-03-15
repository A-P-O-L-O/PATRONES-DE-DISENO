package atuendos.controller;
import atuendos.entity.ServicioAlquiler;
import atuendos.facade.AlquilerFacade;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/alquiler")
public class AlquilerController {

    private final AlquilerFacade alquilerFacade;

    public AlquilerController(AlquilerFacade alquilerFacade) {
        this.alquilerFacade = alquilerFacade;
    }

    @PostMapping
    public ServicioAlquiler registrar(
            @RequestParam String cliente,
            @RequestParam String empleado,
            @RequestParam List<String> prendas,
            @RequestParam String fecha) {

        return alquilerFacade.registrarAlquiler(
                cliente,
                empleado,
                prendas,
                LocalDate.parse(fecha)
        );
    }
}
