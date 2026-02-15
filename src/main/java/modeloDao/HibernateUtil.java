package modeloDao;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class HibernateUtil {

    private static EntityManagerFactory emf;

    static {
        try {
            System.out.println("========================================");
            System.out.println("INICIANDO HibernateUtil...");
            System.out.println("========================================");

            // CAMBIAR ESTE NOMBRE:
            emf = Persistence.createEntityManagerFactory("RegistroMantenimientoPU");
            System.out.println("========================================");
            System.out.println("✓✓✓ ÉXITO: EntityManagerFactory creado");
            System.out.println("========================================");

        } catch (Throwable ex) {
            System.err.println("========================================");
            System.err.println("✗✗✗ ERROR CRÍTICO");
            System.err.println("========================================");
            System.err.println("Mensaje: " + ex.getMessage());
            ex.printStackTrace();

            Throwable causa = ex;
            int nivel = 0;
            while (causa.getCause() != null) {
                causa = causa.getCause();
                nivel++;
                System.err.println("CAUSA nivel " + nivel + ": " + causa.getMessage());
            }
            System.err.println("========================================");

            throw new RuntimeException("No se pudo inicializar Hibernate", ex);
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            throw new IllegalStateException("EntityManagerFactory no inicializado");
        }
        return emf;
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
