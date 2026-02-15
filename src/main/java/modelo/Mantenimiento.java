package modelo;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mantenimientos")
public class Mantenimiento {
   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_mantenimiento")
    private Integer id;
   
    @Column(name = "man_fecha", nullable = false)
    private LocalDate fecha;
   
    @Column(name = "man_problema", nullable = false, columnDefinition = "TEXT")
    private String problema;
   
    @Column(name = "man_diagnostico", nullable = false, columnDefinition = "TEXT")
    private String diagnostico;
   
    @Column(name = "man_trabajo_recibido", nullable = false, columnDefinition = "TEXT")
    private String trabajoRecibido;  // Renombrado para coincidir con la DB y JSP
   
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_vehiculo", nullable = false)
    private Vehiculo vehiculo;
   
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_conductor", nullable = false)
    private Conductor conductor;
   
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fk_tecnico", nullable = false)
    private Tecnico tecnico;
   
    // Constructores
    public Mantenimiento() {}
   
    public Mantenimiento(LocalDate fecha, String problema, String diagnostico,
                         String trabajoRecibido, Vehiculo vehiculo,
                         Conductor conductor, Tecnico tecnico) {
        this.fecha = fecha;
        this.problema = problema;
        this.diagnostico = diagnostico;
        this.trabajoRecibido = trabajoRecibido;
        this.vehiculo = vehiculo;
        this.conductor = conductor;
        this.tecnico = tecnico;
    }
   
    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
   
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
   
    public String getProblema() { return problema; }
    public void setProblema(String problema) { this.problema = problema; }
   
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
   
    public String getTrabajoRecibido() { return trabajoRecibido; }
    public void setTrabajoRecibido(String trabajoRecibido) {
        this.trabajoRecibido = trabajoRecibido;
    }
   
    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }
   
    public Conductor getConductor() { return conductor; }
    public void setConductor(Conductor conductor) { this.conductor = conductor; }
   
    public Tecnico getTecnico() { return tecnico; }
    public void setTecnico(Tecnico tecnico) { this.tecnico = tecnico; }
   
    @Override
    public String toString() {
        return "Mantenimiento #" + id + " - " + fecha +
               " | Vehículo: " + (vehiculo != null ? vehiculo.getPlaca() : "N/A");
    }
}