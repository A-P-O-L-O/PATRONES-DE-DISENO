package atuendos.iterator;

import java.util.List;

public class PrendaIterator implements Iterator<String> {

    private List<String> lista;
    private int posicion = 0;

    public PrendaIterator(List<String> lista) {
        this.lista = lista;
    }

    @Override
    public boolean hasNext() {
        return posicion < lista.size();
    }

    @Override
    public String next() {
        return lista.get(posicion++);
    }
}
