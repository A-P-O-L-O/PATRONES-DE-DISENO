package atuendos.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class ServicioAlquiler {

    @Id
    @GeneratedValue
    private Long numero;

    private LocalDate fechaSolicitud;

    private LocalDate fechaAlquiler;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Empleado empleado;

    @ManyToMany
    private List<Prenda> prendas;

    public Long getNumero() { return numero; }

    public LocalDate getFechaSolicitud() { return fechaSolicitud; }

    public void setFechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }

    public LocalDate getFechaAlquiler() { return fechaAlquiler; }

    public void setFechaAlquiler(LocalDate fechaAlquiler) { this.fechaAlquiler = fechaAlquiler; }

    public Cliente getCliente() { return cliente; }

    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Empleado getEmpleado() { return empleado; }

    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }

    public List<Prenda> getPrendas() { return prendas; }

    public void setPrendas(List<Prenda> prendas) { this.prendas = prendas; }
}