package atuendos.controller;


import atuendos.command.EnviarLavanderiaCommand;
import atuendos.command.Invoker;
import atuendos.entity.Prenda;
import atuendos.repository.PrendaRepository;
import atuendos.service.LavanderiaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lavanderia")
public class LavanderiaController {

    private final LavanderiaService service;
    private final PrendaRepository prendaRepository;

    public LavanderiaController(LavanderiaService service,
                                PrendaRepository prendaRepository) {
        this.service = service;
        this.prendaRepository = prendaRepository;
    }

    @PostMapping("/{referencia}")
    public void registrar(@PathVariable String referencia){

        Prenda prenda = prendaRepository.findById(referencia).orElseThrow();

        service.registrarPrenda(prenda);
    }

    @GetMapping
    public List<Prenda> listar(){
        return service.listar();
    }

    @PostMapping("/enviar/{cantidad}")
    public void enviar(@PathVariable int cantidad){
        service.enviarLavanderia(cantidad);
    }


    @PostMapping("/enviarCommand/{cantidad}")
    public void enviarCommand(@PathVariable int cantidad){

        Invoker invoker = new Invoker();

        invoker.setCommand(
                new EnviarLavanderiaCommand(service, cantidad)
        );

        invoker.ejecutar();
    }
}