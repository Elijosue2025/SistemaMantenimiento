package modeloDao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.TypedQuery;
import modelo.Vehiculo;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import modelo.Conductor;
import modelo.Mantenimiento;
import modelo.MantenimientoDTO;

public class VehiculoDAO {

    public VehiculoDAO(javax.persistence.EntityManagerFactory emf) {
        this.emf = emf;
    }

    private final EntityManagerFactory emf;  // Cambiado a final, no inicializado aqu�

    /**
     * Guarda un nuevo veh�culo
     */
    public void guardar(Vehiculo vehiculo) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(vehiculo);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza un veh�culo existente
     */
    public void actualizar(Vehiculo vehiculo) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(vehiculo);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Obtiene un veh�culo por su ID
     */
    public Vehiculo obtenerPorId(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Vehiculo.class, id);
        } finally {
            em.close();
        }
    }
public List<String> obtenerMarcas() {
    EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
    try {
        return em.createQuery("SELECT DISTINCT v.marca FROM Vehiculo v ORDER BY v.marca", String.class)
                .getResultList();
    } finally {
        em.close();
    }
}
    /**
     * Obtiene todos los veh�culos ordenados por marca y modelo
     */
    public List<Vehiculo> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT v FROM Vehiculo v ORDER BY v.marca, v.modelo",
                    Vehiculo.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca un veh�culo por placa
     */
    public Vehiculo obtenerPorPlaca(String placa) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehiculo> query = em.createQuery(
                    "SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                    Vehiculo.class
            );
            query.setParameter("placa", placa);
            List<Vehiculo> resultados = query.getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }

    /**
     * Busca veh�culos por marca
     */
    public List<Vehiculo> buscarPorMarca(String marca) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehiculo> query = em.createQuery(
                    "SELECT v FROM Vehiculo v "
                    + "WHERE LOWER(v.marca) LIKE LOWER(:marca) "
                    + "ORDER BY v.marca, v.modelo",
                    Vehiculo.class
            );
            query.setParameter("marca", "%" + marca + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca veh�culos por modelo
     */
    public List<Vehiculo> buscarPorModelo(String modelo) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehiculo> query = em.createQuery(
                    "SELECT v FROM Vehiculo v "
                    + "WHERE LOWER(v.modelo) LIKE LOWER(:modelo) "
                    + "ORDER BY v.marca, v.modelo",
                    Vehiculo.class
            );
            query.setParameter("modelo", "%" + modelo + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca veh�culos por a�o
     */
    public List<Vehiculo> buscarPorAnio(Integer anio) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehiculo> query = em.createQuery(
                    "SELECT v FROM Vehiculo v WHERE v.anio = :anio "
                    + "ORDER BY v.marca, v.modelo",
                    Vehiculo.class
            );
            query.setParameter("anio", anio);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca veh�culos por placa (b�squeda parcial)
     */
    public List<Vehiculo> buscarPorPlacaParcial(String placa) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Vehiculo> query = em.createQuery(
                    "SELECT v FROM Vehiculo v "
                    + "WHERE LOWER(v.placa) LIKE LOWER(:placa) "
                    + "ORDER BY v.placa",
                    Vehiculo.class
            );
            query.setParameter("placa", "%" + placa + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Verifica si existe una placa (�til para validaci�n)
     */
    public boolean existePlaca(String placa) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery(
                    "SELECT COUNT(v) FROM Vehiculo v WHERE v.placa = :placa",
                    Long.class
            ).setParameter("placa", placa).getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    /**
     * Verifica si existe una placa excluyendo un ID espec�fico (para
     * actualizaci�n)
     */
    public boolean existePlacaExcepto(String placa, Integer idExcluir) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery(
                    "SELECT COUNT(v) FROM Vehiculo v "
                    + "WHERE v.placa = :placa AND v.id != :id",
                    Long.class
            )
                    .setParameter("placa", placa)
                    .setParameter("id", idExcluir)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    /**
     * Cuenta total de veh�culos
     */
    public Long contarTotal() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT COUNT(v) FROM Vehiculo v",
                    Long.class
            ).getSingleResult();
        } finally {
            em.close();
        }
    }

    public List<MantenimientoDTO> obtenerHistorialDetallado(Integer idVehiculo) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<MantenimientoDTO> query = em.createQuery(
                    "SELECT new modelo.MantenimientoDTO("
                    + "m.id, m.fecha, m.problema, m.diagnostico, m.trabajoRecibido, "
                    + "v.id, v.placa, v.marca, v.modelo, v.anio, "
                    + "c.id, c.cedula, c.nombre, c.apellido, c.telefono, "
                    + "t.id, t.cedulaRuc, t.razonSocial, t.correo, t.direccion"
                    + ") FROM Mantenimiento m "
                    + "JOIN m.vehiculo v "
                    + "JOIN m.conductor c "
                    + "JOIN m.tecnico t "
                    + "WHERE v.id = :idVehiculo "
                    + "ORDER BY m.fecha DESC",
                    MantenimientoDTO.class
            );
            query.setParameter("idVehiculo", idVehiculo);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Obtiene conductores asociados a un veh�culo (via mantenimientos)
     * @param idVehiculo
     */
    public Set<Conductor> obtenerConductoresPorVehiculo(Integer idVehiculo) {
        List<Mantenimiento> mantenimientos = obtenerHistorial(idVehiculo);  // M�todo existente
        return mantenimientos.stream()
                .map(Mantenimiento::getConductor)
                .collect(Collectors.toSet());
    }

    public List<Mantenimiento> obtenerHistorial(Integer idVehiculo) {
        EntityManager em = emf.createEntityManager();
        try {   
            TypedQuery<Mantenimiento> query = em.createQuery(
                    "SELECT m FROM Mantenimiento m "
                    + "JOIN FETCH m.tecnico "
                    + // Carga t�cnico para detalles
                    "WHERE m.vehiculo.id = :idVehiculo "
                    + "ORDER BY m.fecha DESC",
                    Mantenimiento.class
            );
            query.setParameter("idVehiculo", idVehiculo);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

   
}
