package atuendos.entity;

import jakarta.persistence.Entity;

@Entity
public class Disfraz extends Prenda {

    private String nombre;

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }
}