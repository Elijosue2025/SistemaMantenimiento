package modelo;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "conductores")
public class Conductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_conductor")
    private Integer id;

    @Column(name = "con_cedula", nullable = false, unique = true, length = 20)
    private String cedula;

    @Column(name = "con_nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "con_apellido", nullable = false, length = 50)
    private String apellido;

    @Column(name = "con_telefono", nullable = false, length = 15)
    private String telefono;

    @OneToMany(mappedBy = "conductor", fetch = FetchType.LAZY)
    private List<Mantenimiento> mantenimientos;

    // Constructores
    public Conductor() {}

    public Conductor(String cedula, String nombre, String apellido, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public List<Mantenimiento> getMantenimientos() { return mantenimientos; }
    public void setMantenimientos(List<Mantenimiento> mantenimientos) { this.mantenimientos = mantenimientos; }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + cedula + ")";
    }
}
