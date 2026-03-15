package atuendos.controller;

import atuendos.entity.Cliente;
import atuendos.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente){
        return service.guardar(cliente);
    }

    @GetMapping
    public List<Cliente> listar(){
        return service.listar();
    }
}
