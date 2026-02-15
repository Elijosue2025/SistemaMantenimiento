/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author Josue
 */
public class MantenimientoDTO {
    private Integer idMantenimiento;
    private LocalDate fecha;
    private String problema;
    private String diagnostico;
    private String trabajoRecibido;
    
    // Detalles de Vehículo
    private Integer idVehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private Integer anio;
    
    // Detalles de Conductor (dueño)
    private Integer idConductor;
    private String cedulaConductor;
    private String nombreConductor;
    private String apellidoConductor;
    private String telefonoConductor;
    
    // Detalles de Técnico
    private Integer idTecnico;
    private String cedulaRucTecnico;
    private String razonSocialTecnico;
    private String correoTecnico;
    private String direccionTecnico;
    
    // Constructor vacío
    public MantenimientoDTO() {}
    
    // Constructor completo (para mapear desde consulta)
    public MantenimientoDTO(Integer idMantenimiento, LocalDate fecha, String problema, String diagnostico, String trabajoRecibido,
                            Integer idVehiculo, String placa, String marca, String modelo, Integer anio,
                            Integer idConductor, String cedulaConductor, String nombreConductor, String apellidoConductor, String telefonoConductor,
                            Integer idTecnico, String cedulaRucTecnico, String razonSocialTecnico, String correoTecnico, String direccionTecnico) {
        this.idMantenimiento = idMantenimiento;
        this.fecha = fecha;
        this.problema = problema;
        this.diagnostico = diagnostico;
        this.trabajoRecibido = trabajoRecibido;
        this.idVehiculo = idVehiculo;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.idConductor = idConductor;
        this.cedulaConductor = cedulaConductor;
        this.nombreConductor = nombreConductor;
        this.apellidoConductor = apellidoConductor;
        this.telefonoConductor = telefonoConductor;
        this.idTecnico = idTecnico;
        this.cedulaRucTecnico = cedulaRucTecnico;
        this.razonSocialTecnico = razonSocialTecnico;
        this.correoTecnico = correoTecnico;
        this.direccionTecnico = direccionTecnico;
    }

    // Getters y Setters (genera todos para cada campo)
    public Integer getIdMantenimiento() { return idMantenimiento; }
    public void setIdMantenimiento(Integer idMantenimiento) { this.idMantenimiento = idMantenimiento; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getProblema() { return problema; }
    public void setProblema(String problema) { this.problema = problema; }
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    public String getTrabajoRecibido() { return trabajoRecibido; }
    public void setTrabajoRecibido(String trabajoRecibido) { this.trabajoRecibido = trabajoRecibido; }
    public Integer getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(Integer idVehiculo) { this.idVehiculo = idVehiculo; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }
    public Integer getIdConductor() { return idConductor; }
    public void setIdConductor(Integer idConductor) { this.idConductor = idConductor; }
    public String getCedulaConductor() { return cedulaConductor; }
    public void setCedulaConductor(String cedulaConductor) { this.cedulaConductor = cedulaConductor; }
    public String getNombreConductor() { return nombreConductor; }
    public void setNombreConductor(String nombreConductor) { this.nombreConductor = nombreConductor; }
    public String getApellidoConductor() { return apellidoConductor; }
    public void setApellidoConductor(String apellidoConductor) { this.apellidoConductor = apellidoConductor; }
    public String getTelefonoConductor() { return telefonoConductor; }
    public void setTelefonoConductor(String telefonoConductor) { this.telefonoConductor = telefonoConductor; }
    public Integer getIdTecnico() { return idTecnico; }
    public void setIdTecnico(Integer idTecnico) { this.idTecnico = idTecnico; }
    public String getCedulaRucTecnico() { return cedulaRucTecnico; }
    public void setCedulaRucTecnico(String cedulaRucTecnico) { this.cedulaRucTecnico = cedulaRucTecnico; }
    public String getRazonSocialTecnico() { return razonSocialTecnico; }
    public void setRazonSocialTecnico(String razonSocialTecnico) { this.razonSocialTecnico = razonSocialTecnico; }
    public String getCorreoTecnico() { return correoTecnico; }
    public void setCorreoTecnico(String correoTecnico) { this.correoTecnico = correoTecnico; }
    public String getDireccionTecnico() { return direccionTecnico; }
    public void setDireccionTecnico(String direccionTecnico) { this.direccionTecnico = direccionTecnico; }
}
