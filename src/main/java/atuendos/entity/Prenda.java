package atuendos.entity;

import atuendos.Enum.Talla;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Prenda {

    @Id
    private String referencia;

    private String color;
    private String marca;

    @Enumerated(EnumType.STRING)
    private Talla talla;

    private double valorAlquiler;

    private boolean disponible = true;

    public String getReferencia() { return referencia; }
    public void setReferencia(String referencia) { this.referencia = referencia; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public Talla getTalla() { return talla; }
    public void setTalla(Talla talla) { this.talla = talla; }

    public double getValorAlquiler() { return valorAlquiler; }
    public void setValorAlquiler(double valorAlquiler) { this.valorAlquiler = valorAlquiler; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
