package atuendos.controller;

import atuendos.entity.Empleado;
import atuendos.service.EmpleadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @PostMapping
    public Empleado crear(@RequestBody Empleado empleado){
        return service.guardar(empleado);
    }

    @GetMapping
    public List<Empleado> listar(){
        return service.listar();
    }
}