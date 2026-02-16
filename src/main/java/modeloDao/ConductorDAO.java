package modeloDao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.TypedQuery;
import modelo.Conductor;
import java.util.List;

public class ConductorDAO {
   
   
    // Nuevo constructor que acepta EntityManagerFactory
    public ConductorDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private final EntityManagerFactory emf;  // Cambiado a final, no inicializado aquí
   
    /**
     * Guarda un nuevo conductor
     */
    public void guardar(Conductor conductor) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(conductor);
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
     * Actualiza un conductor existente
     */
    public void actualizar(Conductor conductor) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(conductor);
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
     * Obtiene un conductor por su ID
     */
    public Conductor obtenerPorId(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Conductor.class, id);
        } finally {
            em.close();
        }
    }
   
    /**
     * Obtiene todos los conductores ordenados por nombre
     */
    public List<Conductor> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Conductor c ORDER BY c.nombre, c.apellido",
                Conductor.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Busca un conductor por cédula
     */
    public Conductor obtenerPorCedula(String cedula) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Conductor> query = em.createQuery(
                "SELECT c FROM Conductor c WHERE c.cedula = :cedula",
                Conductor.class
            );
            query.setParameter("cedula", cedula);
            List<Conductor> resultados = query.getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }
   
    /**
     * Busca conductores por nombre o apellido (búsqueda parcial)
     */
    public List<Conductor> buscarPorNombre(String nombre) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Conductor> query = em.createQuery(
                "SELECT c FROM Conductor c " +
                "WHERE LOWER(c.nombre) LIKE LOWER(:nombre) " +
                "OR LOWER(c.apellido) LIKE LOWER(:nombre) " +
                "ORDER BY c.nombre, c.apellido",
                Conductor.class
            );
            query.setParameter("nombre", "%" + nombre + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
   
    /**
     * Verifica si existe una cédula (útil para validación)
     */
    public boolean existeCedula(String cedula) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(c) FROM Conductor c WHERE c.cedula = :cedula",
                Long.class
            ).setParameter("cedula", cedula).getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
   
    /**
     * Verifica si existe una cédula excluyendo un ID específico (para actualización)
     */
    public boolean existeCedulaExcepto(String cedula, Integer idExcluir) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(c) FROM Conductor c " +
                "WHERE c.cedula = :cedula AND c.id != :id",
                Long.class
            )
            .setParameter("cedula", cedula)
            .setParameter("id", idExcluir)
            .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
    
    
    
   
    /**
     * Cuenta total de conductores
     */
    public Long contarTotal() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(c) FROM Conductor c",
                Long.class
            ).getSingleResult();
        } finally {
            em.close();
        }
    }
}