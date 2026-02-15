package modeloDao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.TypedQuery;
import modelo.Tecnico;
import java.util.List;

public class TecnicoDAO {
    
    private final EntityManagerFactory emf;

    // Constructor que recibe el EMF
    public TecnicoDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /**
     * Guarda un nuevo técnico
     */
    public void guardar(Tecnico tecnico) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (tecnico.getActivo() == null) {
                tecnico.setActivo(true);
            }
            em.persist(tecnico);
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
     * Actualiza un técnico existente
     */
    public void actualizar(Tecnico tecnico) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(tecnico);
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
     * Desactiva un técnico (eliminación lógica)
     */
    public void desactivar(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Tecnico tecnico = em.find(Tecnico.class, id);
            if (tecnico != null) {
                tecnico.setActivo(false);
                em.merge(tecnico);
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
     * Activa un técnico
     */
    public void activar(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Tecnico tecnico = em.find(Tecnico.class, id);
            if (tecnico != null) {
                tecnico.setActivo(true);
                em.merge(tecnico);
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
     * Obtiene un técnico por su ID
     */
    public Tecnico obtenerPorId(Integer id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Tecnico.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * Obtiene todos los técnicos (incluye inactivos)
     */
    public List<Tecnico> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT t FROM Tecnico t ORDER BY t.razonSocial",
                Tecnico.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Obtiene solo los técnicos activos
     */
    public List<Tecnico> obtenerActivos() {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Tecnico> query = em.createQuery(
                "SELECT t FROM Tecnico t WHERE t.activo = true ORDER BY t.razonSocial",
                Tecnico.class
            );
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca un técnico por cédula/RUC (exacta)
     */
    public Tecnico obtenerPorCedulaRuc(String cedulaRuc) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Tecnico> query = em.createQuery(
                "SELECT t FROM Tecnico t WHERE t.cedulaRuc = :cedulaRuc",
                Tecnico.class
            );
            query.setParameter("cedulaRuc", cedulaRuc);
            List<Tecnico> resultados = query.getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }

    /**
     * Busca técnicos por razón social (búsqueda parcial LIKE)
     */
    public List<Tecnico> buscarPorRazonSocial(String razonSocial) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Tecnico> query = em.createQuery(
                "SELECT t FROM Tecnico t " +
                "WHERE LOWER(t.razonSocial) LIKE LOWER(:razonSocial) " +
                "ORDER BY t.razonSocial",
                Tecnico.class
            );
            query.setParameter("razonSocial", "%" + razonSocial + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca técnicos por correo (búsqueda parcial LIKE)
     */
    public List<Tecnico> buscarPorCorreo(String correo) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Tecnico> query = em.createQuery(
                "SELECT t FROM Tecnico t " +
                "WHERE LOWER(t.correo) LIKE LOWER(:correo) " +
                "ORDER BY t.razonSocial",
                Tecnico.class
            );
            query.setParameter("correo", "%" + correo + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca técnicos por dirección (búsqueda parcial LIKE)
     */
    public List<Tecnico> buscarPorDireccion(String direccion) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Tecnico> query = em.createQuery(
                "SELECT t FROM Tecnico t " +
                "WHERE LOWER(t.direccion) LIKE LOWER(:direccion) " +
                "ORDER BY t.razonSocial",
                Tecnico.class
            );
            query.setParameter("direccion", "%" + direccion + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Verifica si existe una cédula/RUC
     */
    public boolean existeCedulaRuc(String cedulaRuc) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(t) FROM Tecnico t WHERE t.cedulaRuc = :cedulaRuc",
                Long.class
            ).setParameter("cedulaRuc", cedulaRuc).getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    /**
     * Verifica si existe una cédula/RUC excluyendo un ID específico
     */
    public boolean existeCedulaRucExcepto(String cedulaRuc, Integer idExcluir) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(t) FROM Tecnico t " +
                "WHERE t.cedulaRuc = :cedulaRuc AND t.id != :id",
                Long.class
            )
            .setParameter("cedulaRuc", cedulaRuc)
            .setParameter("id", idExcluir)
            .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    /**
     * Cuenta total de técnicos activos
     */
    public Long contarActivos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(t) FROM Tecnico t WHERE t.activo = true",
                Long.class
            ).getSingleResult();
        } finally {
            em.close();
        }
    }

    /**
     * Cuenta total de técnicos
     */
    public Long contarTotal() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(t) FROM Tecnico t",
                Long.class
            ).getSingleResult();
        } finally {
            em.close();
        }
    }
}