package atuendos.entity;
import jakarta.persistence.Entity;

@Entity
public class VestidoDama extends Prenda {

    private boolean pedreria;
    private boolean largo;
    private int piezas;

    public boolean isPedreria() { return pedreria; }
    public void setPedreria(boolean pedreria) { this.pedreria = pedreria; }

    public boolean isLargo() { return largo; }
    public void setLargo(boolean largo) { this.largo = largo; }

    public int getPiezas() { return piezas; }
    public void setPiezas(int piezas) { this.piezas = piezas; }
}