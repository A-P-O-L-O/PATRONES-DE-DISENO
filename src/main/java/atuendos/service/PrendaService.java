package atuendos.service;
import atuendos.Enum.Talla;
import atuendos.entity.Prenda;
import atuendos.repository.PrendaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrendaService {

    private final PrendaRepository prendaRepository;

    public PrendaService(PrendaRepository prendaRepository) {
        this.prendaRepository = prendaRepository;
    }

    public Prenda guardar(Prenda prenda){
        return prendaRepository.save(prenda);
    }

    public List<Prenda> listar(){
        return prendaRepository.findAll();
    }

    public List<Prenda> buscarPorTalla(Talla talla){
        return prendaRepository.findAll()
                .stream()
                .filter(p -> p.getTalla()==talla)
                .toList();
    }

}
