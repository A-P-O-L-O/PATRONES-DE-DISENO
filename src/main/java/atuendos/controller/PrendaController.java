package atuendos.controller;

import atuendos.entity.Prenda;
import atuendos.Enum.Talla;
import atuendos.service.PrendaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prendas")
public class PrendaController {

    private final PrendaService service;

    public PrendaController(PrendaService service) {
        this.service = service;
    }

    @PostMapping
    public Prenda crear(@RequestBody Prenda prenda){
        return service.guardar(prenda);
    }

    @GetMapping
    public List<Prenda> listar(){
        return service.listar();
    }

    @GetMapping("/talla/{talla}")
    public List<Prenda> buscarPorTalla(@PathVariable Talla talla){
        return service.buscarPorTalla(talla);
    }
}