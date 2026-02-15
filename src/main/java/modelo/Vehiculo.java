package modelo;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "vehiculos")
public class Vehiculo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_vehiculo")
    private Integer id;

    @Column(name = "vi_placa", nullable = false, unique = true, length = 10)
    private String placa;

    @Column(name = "vi_marca", nullable = false, length = 50)
    private String marca;

    @Column(name = "vi_modelo", nullable = false, length = 50)
    private String modelo;

    @Column(name = "vi_anio", nullable = false)
    private Integer anio;

    @OneToMany(mappedBy = "vehiculo", fetch = FetchType.LAZY)
    private List<Mantenimiento> mantenimientos;

    // Constructores
    public Vehiculo() {}

    public Vehiculo(String placa, String marca, String modelo, Integer anio) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public List<Mantenimiento> getMantenimientos() { return mantenimientos; }
    public void setMantenimientos(List<Mantenimiento> mantenimientos) { this.mantenimientos = mantenimientos; }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + anio + ")";
    }
}
