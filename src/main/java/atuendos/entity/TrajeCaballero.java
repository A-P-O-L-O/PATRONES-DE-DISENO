package atuendos.entity;
import atuendos.Enum.TipoTraje;
import jakarta.persistence.*;

@Entity
public class TrajeCaballero extends Prenda {

    @Enumerated(EnumType.STRING)
    private TipoTraje tipoTraje;

    private String accesorio;

    public TipoTraje getTipoTraje() { return tipoTraje; }

    public void setTipoTraje(TipoTraje tipoTraje) { this.tipoTraje = tipoTraje; }

    public String getAccesorio() { return accesorio; }

    public void setAccesorio(String accesorio) { this.accesorio = accesorio; }
}
