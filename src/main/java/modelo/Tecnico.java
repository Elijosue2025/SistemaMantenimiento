package modelo;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "tecnicos")
public class Tecnico {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_tecnico")
    private Integer id;
    
    @Column(name = "tec_cedula_ruc", nullable = false, unique = true, length = 20)
    private String cedulaRuc;
    
    @Column(name = "tec_razon_social", nullable = false, length = 100)
    private String razonSocial;
    
    @Column(name = "tec_correo", nullable = false, length = 100)
    private String correo;
    
    @Column(name = "tec_direccion", nullable = false, length = 200)
    private String direccion;
    
    @Column(name = "tec_activo", nullable = false)
    private Boolean activo = true;
    
    @OneToMany(mappedBy = "tecnico", fetch = FetchType.LAZY)
    private List<Mantenimiento> mantenimientos;
    
    // Constructores
    public Tecnico() {
        this.activo = true;
    }
    
    public Tecnico(String cedulaRuc, String razonSocial, String correo, String direccion) {
        this.cedulaRuc = cedulaRuc;
        this.razonSocial = razonSocial;
        this.correo = correo;
        this.direccion = direccion;
        this.activo = true;
    }
    
    // Getters y Setters
    public Integer getId() { 
        return id; 
    }
    
    public void setId(Integer id) { 
        this.id = id; 
    }
    
    public String getCedulaRuc() { 
        return cedulaRuc; 
    }
    
    public void setCedulaRuc(String cedulaRuc) { 
        this.cedulaRuc = cedulaRuc; 
    }
    
    public String getRazonSocial() { 
        return razonSocial; 
    }
    
    public void setRazonSocial(String razonSocial) { 
        this.razonSocial = razonSocial; 
    }
    
    public String getCorreo() { 
        return correo; 
    }
    
    public void setCorreo(String correo) { 
        this.correo = correo; 
    }
    
    public String getDireccion() { 
        return direccion; 
    }
    
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
    }
    
    public Boolean getActivo() { 
        return activo; 
    }
    
    public void setActivo(Boolean activo) { 
        this.activo = activo; 
    }
    
    public List<Mantenimiento> getMantenimientos() { 
        return mantenimientos; 
    }
    
    public void setMantenimientos(List<Mantenimiento> mantenimientos) { 
        this.mantenimientos = mantenimientos; 
    }
    
    @Override
    public String toString() {
        return razonSocial + " (" + cedulaRuc + ")" + (activo ? "" : " [INACTIVO]");
    }
}