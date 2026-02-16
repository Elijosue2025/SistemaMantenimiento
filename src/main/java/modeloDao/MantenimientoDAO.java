package modeloDao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.TypedQuery;
import modelo.Mantenimiento;
import java.time.LocalDate;
import java.util.List;
import modelo.Conductor;
import modelo.MantenimientoDTO;
import modelo.Tecnico;

public class MantenimientoDAO {
   
     public MantenimientoDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private final EntityManagerFactory emf;
   
   
   
    /**
     * Guarda un nuevo mantenimiento
     */
    public void guardar(Mantenimiento mantenimiento) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(mantenimiento);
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
    public List<MantenimientoDTO> buscarPorProblema(String problema) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<MantenimientoDTO> query = em.createQuery(
                "SELECT new modelo.MantenimientoDTO(" +
                "m.id, m.fecha, m.problema, m.diagnostico, m.trabajoRecibido, " +
                "v.id, v.placa, v.marca, v.modelo, v.anio, " +
                "c.id, c.cedula, c.nombre, c.apellido, c.telefono, " +
                "t.id, t.cedulaRuc, t.razonSocial, t.correo, t.direccion" +
                ") FROM Mantenimiento m " +
                "JOIN m.vehiculo v " +
                "JOIN m.conductor c " +
                "JOIN m.tecnico t " +
                "WHERE LOWER(m.problema) LIKE LOWER(:problema) " +
                "ORDER BY m.fecha DESC",
                MantenimientoDTO.class
            );
            query.setParameter("problema", "%" + problema + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Actualiza un mantenimiento existente
     */
    public void actualizar(Mantenimiento mantenimiento) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(mantenimiento);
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
     * Elimina un mantenimiento
     */
    public void eliminar(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Mantenimiento m = em.find(Mantenimiento.class, id);
            if (m != null) {
                em.remove(m);
            }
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
     * Obtiene un mantenimiento por su ID
     */
    public Mantenimiento obtenerPorId(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Mantenimiento.class, id);
        } finally {
            em.close();
        }
    }
   
    /**
     * Obtiene todos los mantenimientos ordenados por fecha descendente
     */
    public List<Mantenimiento> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT m FROM Mantenimiento m ORDER BY m.fecha DESC",
                Mantenimiento.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Obtiene mantenimientos por vehículo
     */
    public List<Mantenimiento> obtenerPorVehiculo(Integer idVehiculo) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m WHERE m.vehiculo.id = :idVehiculo " +
                "ORDER BY m.fecha DESC",
                Mantenimiento.class
            );
            query.setParameter("idVehiculo", idVehiculo);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Obtiene mantenimientos por conductor
     */
    public List<Mantenimiento> obtenerPorConductor(Integer idConductor) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m WHERE m.conductor.id = :idConductor " +
                "ORDER BY m.fecha DESC",
                Mantenimiento.class
            );
            query.setParameter("idConductor", idConductor);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Obtiene mantenimientos por técnico
     */
    public List<Mantenimiento> obtenerPorTecnico(Integer idTecnico) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m WHERE m.tecnico.id = :idTecnico " +
                "ORDER BY m.fecha DESC",
                Mantenimiento.class
            );
            query.setParameter("idTecnico", idTecnico);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Obtiene mantenimientos por rango de fechas
     */
    public List<Mantenimiento> obtenerPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m " +
                "WHERE m.fecha BETWEEN :fechaInicio AND :fechaFin " +
                "ORDER BY m.fecha DESC",
                Mantenimiento.class
            );
            query.setParameter("fechaInicio", fechaInicio);
            query.setParameter("fechaFin", fechaFin);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Busca mantenimientos por placa de vehículo
     */
    public List<Mantenimiento> buscarPorPlaca(String placa) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m " +
                "WHERE LOWER(m.vehiculo.placa) LIKE LOWER(:placa) " +
                "ORDER BY m.fecha DESC",
                Mantenimiento.class
            );
            query.setParameter("placa", "%" + placa + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Filtra por marca de vehículo
     */
    public List<Mantenimiento> filtrarPorMarca(String marca) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m " +
                "WHERE LOWER(m.vehiculo.marca) LIKE LOWER(:marca) " +
                "ORDER BY m.fecha DESC",
                Mantenimiento.class
            );
            query.setParameter("marca", "%" + marca + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Filtra por técnico
     */
    public List<Mantenimiento> filtrarPorTecnico(Tecnico tecnico) {
        return obtenerPorTecnico(tecnico.getId());
    }
   
    /**
     * Obtiene el historial de un vehículo
     */
    public List<Mantenimiento> obtenerHistorialVehiculo(Integer idVehiculo) {
        return obtenerPorVehiculo(idVehiculo);
    }
   public List<Mantenimiento> filtrarPorConductor(Conductor conductor) {
    return obtenerPorConductor(conductor.getId());
}
    /**
     * Cuenta total de mantenimientos
     */
    public Long contarTotal() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(m) FROM Mantenimiento m",
                Long.class
            ).getSingleResult();
        } finally {
            em.close();
        }
    }
   public List<MantenimientoDTO> obtenerTodosDetallados() {
    EntityManager em = emf.createEntityManager();
    try {
        TypedQuery<MantenimientoDTO> query = em.createQuery(
            "SELECT new modelo.MantenimientoDTO(" +
            "m.id, m.fecha, m.problema, m.diagnostico, m.trabajoRecibido, " +
            "v.id, v.placa, v.marca, v.modelo, v.anio, " +
            "c.id, c.cedula, c.nombre, c.apellido, c.telefono, " +
            "t.id, t.cedulaRuc, t.razonSocial, t.correo, t.direccion" +
            ") FROM Mantenimiento m " +
            "JOIN m.vehiculo v " +
            "JOIN m.conductor c " +
            "JOIN m.tecnico t " +
            "ORDER BY m.fecha DESC",
            MantenimientoDTO.class
        );
        return query.getResultList();
    } finally {
        em.close();
    }
}
   //reporte
   public List<MantenimientoDTO> obtenerPorFecha(LocalDate fecha) {
    EntityManager em = emf.createEntityManager();
    try {
        TypedQuery<MantenimientoDTO> query = em.createQuery(
            "SELECT new modelo.MantenimientoDTO(" +
            "m.id, m.fecha, m.problema, m.diagnostico, m.trabajoRecibido, " +
            "v.id, v.placa, v.marca, v.modelo, v.anio, " +
            "c.id, c.cedula, c.nombre, c.apellido, c.telefono, " +
            "t.id, t.cedulaRuc, t.razonSocial, t.correo, t.direccion" +
            ") FROM Mantenimiento m " +
            "JOIN m.vehiculo v " +
            "JOIN m.conductor c " +
            "JOIN m.tecnico t " +
            "WHERE m.fecha = :fecha " +
            "ORDER BY m.fecha DESC",
            MantenimientoDTO.class
        );
        query.setParameter("fecha", fecha);
        return query.getResultList();
    } finally {
        em.close();
    }
}

public List<MantenimientoDTO> obtenerPorTecnicoYFecha(Integer idTecnico, LocalDate fecha) {
    EntityManager em = emf.createEntityManager();
    try {
        TypedQuery<MantenimientoDTO> query = em.createQuery(
            "SELECT new modelo.MantenimientoDTO(" +
            "m.id, m.fecha, m.problema, m.diagnostico, m.trabajoRecibido, " +
            "v.id, v.placa, v.marca, v.modelo, v.anio, " +
            "c.id, c.cedula, c.nombre, c.apellido, c.telefono, " +
            "t.id, t.cedulaRuc, t.razonSocial, t.correo, t.direccion" +
            ") FROM Mantenimiento m " +
            "JOIN m.vehiculo v " +
            "JOIN m.conductor c " +
            "JOIN m.tecnico t " +
            "WHERE m.tecnico.id = :idTecnico AND m.fecha = :fecha " +
            "ORDER BY m.fecha DESC",
            MantenimientoDTO.class
        );
        query.setParameter("idTecnico", idTecnico);
        query.setParameter("fecha", fecha);
        return query.getResultList();
    } finally {
        em.close();
    }
}
    /**
     * Obtiene los últimos N mantenimientos
     */
    public List<Mantenimiento> obtenerUltimos(int cantidad) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Mantenimiento> query = em.createQuery(
                "SELECT m FROM Mantenimiento m ORDER BY m.fecha DESC, m.id DESC",
                Mantenimiento.class
            );
            query.setMaxResults(cantidad);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}