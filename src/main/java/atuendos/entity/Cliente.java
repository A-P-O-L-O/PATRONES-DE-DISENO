package atuendos.entity;

import jakarta.persistence.Entity;

@Entity
public class Cliente extends Persona {

    private String correo;

    public String getCorreo() { return correo; }

    public void setCorreo(String correo) { this.correo = correo; }
}