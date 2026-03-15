package atuendos.composite;

import java.util.ArrayList;
import java.util.List;

public class PaquetePrendasComposite implements AlquilerComponent {

    private List<AlquilerComponent> componentes = new ArrayList<>();

    public void agregar(AlquilerComponent componente) {
        componentes.add(componente);
    }

    @Override
    public double calcularCosto() {

        double total = 0;

        for (AlquilerComponent c : componentes) {
            total += c.calcularCosto();
        }

        return total;
    }
}
