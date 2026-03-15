package atuendos.service;
import atuendos.adapter.LavanderiaAdapter;
import atuendos.adapter.LavanderiaExternaService;
import atuendos.entity.Prenda;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Service
public class LavanderiaService {

    private Queue<Prenda> cola = new LinkedList<>();

    public void registrarPrenda(Prenda prenda){
        cola.add(prenda);
    }

    public List<Prenda> listar(){
        return cola.stream().toList();
    }

    public void enviarLavanderia(int cantidad){

        LavanderiaAdapter adapter =
                new LavanderiaAdapter(new LavanderiaExternaService());

        for(int i=0;i<cantidad;i++){

            Prenda p = cola.poll();

            if(p!=null){
                adapter.enviarPrenda(p);
            }
        }
    }
}