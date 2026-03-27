package atuendos.service;
import atuendos.adapter.LavanderiaAdapter;
import atuendos.adapter.LavanderiaExternaService;
import atuendos.entity.Prenda;
import atuendos.strategy.PrioridadNormal;
import atuendos.strategy.PrioridadStrategy;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Service
public class LavanderiaService {

    private PrioridadStrategy strategy = new PrioridadNormal();

    private Queue<Prenda> cola = new LinkedList<>();


    public List<Prenda> listar(){
        return cola.stream().toList();
    }

    public void setStrategy(PrioridadStrategy strategy){
        this.strategy = strategy;
    }


    public void registrarPrenda(Prenda prenda){

        int prioridad = strategy.calcularPrioridad(prenda);

        System.out.println("Prioridad asignada: " + prioridad);

        cola.add(prenda);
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