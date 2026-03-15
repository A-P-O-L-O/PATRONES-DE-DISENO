package atuendos.service;

import atuendos.entity.ServicioAlquiler;
import atuendos.repository.ServicioAlquilerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AlquilerService {

    private final ServicioAlquilerRepository repository;

    public AlquilerService(ServicioAlquilerRepository repository) {
        this.repository = repository;
    }

    public ServicioAlquiler guardar(ServicioAlquiler alquiler){
        return repository.save(alquiler);
    }

    public ServicioAlquiler buscar(Long numero){
        return repository.findById(numero).orElseThrow();
    }

    public List<ServicioAlquiler> buscarPorFecha(LocalDate fecha){

        return repository.findAll()
                .stream()
                .filter(a -> a.getFechaAlquiler().equals(fecha))
                .toList();
    }

}