package controlador;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Conductor;
import modelo.Mantenimiento;
import modelo.MantenimientoDTO;
import modelo.Tecnico;
import modelo.Vehiculo;
import modeloDao.ConductorDAO;
import modeloDao.HibernateUtil;
import modeloDao.MantenimientoDAO;
import modeloDao.TecnicoDAO;
import modeloDao.VehiculoDAO;

public class MantenimientoServlet extends HttpServlet {
    private final MantenimientoDAO mantenimientoDAO = new MantenimientoDAO(HibernateUtil.getEntityManagerFactory());
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO(HibernateUtil.getEntityManagerFactory());
    private final ConductorDAO conductorDAO = new ConductorDAO(HibernateUtil.getEntityManagerFactory());
    private final TecnicoDAO tecnicoDAO = new TecnicoDAO(HibernateUtil.getEntityManagerFactory());

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null || action.equals("listar")) {
            listar(req, res);
        } else if (action.equals("nuevo")) {
            nuevo(req, res);
        } else if (action.equals("ver")) {
            ver(req, res);
        } else if (action.equals("editar")) {
            editar(req, res);
        } else if (action.equals("filtrarMarca")) {
            filtrarMarca(req, res);
        } else if (action.equals("filtrarTecnico")) {
            filtrarTecnico(req, res);
        } else if (action.equals("historialVehiculo")) {
            historialVehiculo(req, res);
        } else if (action.equals("buscarPorProblema")) {
            buscarPorProblema(req, res);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action.equals("guardar")) {
            guardar(req, res);
        } else if (action.equals("actualizar")) {
            actualizar(req, res);
        } else if (action.equals("eliminar")) {
            eliminar(req, res);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            List<MantenimientoDTO> mantenimientos = mantenimientoDAO.obtenerTodosDetallados();
            List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();
            List<Conductor> conductores = conductorDAO.obtenerTodos();  // ← AÑADIDO
            List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();
            List<String> marcas = vehiculoDAO.obtenerMarcas();

            req.setAttribute("mantenimientos", mantenimientos);
            req.setAttribute("vehiculos", vehiculos);
            req.setAttribute("conductores", conductores);  // ← AÑADIDO
            req.setAttribute("tecnicos", tecnicos);
            req.setAttribute("marcas", marcas);

            req.getRequestDispatcher("/Vistas/Mantenimiento.jsp").forward(req, res);
        } catch (Exception e) {
            req.setAttribute("error", "Error al cargar mantenimientos: " + e.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, res);
        }
    }

    private void buscarPorProblema(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String problema = req.getParameter("busquedaProblema");
        List<MantenimientoDTO> mantenimientos = mantenimientoDAO.buscarPorProblema(problema);
        List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();
        List<Conductor> conductores = conductorDAO.obtenerTodos();  // ← AÑADIDO
        List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();
        List<String> marcas = vehiculoDAO.obtenerMarcas();

        req.setAttribute("mantenimientos", mantenimientos);
        req.setAttribute("vehiculos", vehiculos);
        req.setAttribute("conductores", conductores);  // ← AÑADIDO
        req.setAttribute("tecnicos", tecnicos);
        req.setAttribute("marcas", marcas);

        req.getRequestDispatcher("/Vistas/Mantenimiento.jsp").forward(req, res);
    }

    private void nuevo(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();
            List<Conductor> conductores = conductorDAO.obtenerTodos();
            List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();

            req.setAttribute("vehiculos", vehiculos);
            req.setAttribute("conductores", conductores);
            req.setAttribute("tecnicos", tecnicos);

            req.getRequestDispatcher("/nuevo_mantenimiento.jsp").forward(req, res);
        } catch (Exception e) {
            System.err.println("Error en nuevo: " + e.getMessage());
            req.setAttribute("error", "Error al cargar formulario: " + e.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, res);
        }
    }

    private void ver(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Integer id = Integer.parseInt(req.getParameter("id"));
            Mantenimiento m = mantenimientoDAO.obtenerPorId(id);
            if (m == null) {
                req.setAttribute("error", "Mantenimiento no encontrado");
                req.getRequestDispatcher("/listar_mantenimientos.jsp").forward(req, res);
                return;
            }
            req.setAttribute("mantenimiento", m);
            req.getRequestDispatcher("/ver_mantenimiento.jsp").forward(req, res);
        } catch (Exception e) {
            System.err.println("Error en ver: " + e.getMessage());
            req.setAttribute("error", "Error al cargar mantenimiento: " + e.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, res);
        }
    }

    private void editar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Integer id = Integer.parseInt(req.getParameter("id"));
            Mantenimiento m = mantenimientoDAO.obtenerPorId(id);
            if (m == null) {
                req.setAttribute("error", "Mantenimiento no encontrado");
                req.getRequestDispatcher("/MantenimientoServlet").forward(req, res);
                return;
            }
            List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();
            List<Conductor> conductores = conductorDAO.obtenerTodos();
            List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();

            req.setAttribute("mantenimiento", m);
            req.setAttribute("vehiculos", vehiculos);
            req.setAttribute("conductores", conductores);
            req.setAttribute("tecnicos", tecnicos);

            req.getRequestDispatcher("/editar_mantenimiento.jsp").forward(req, res);
        } catch (Exception e) {
            System.err.println("Error en editar: " + e.getMessage());
            req.setAttribute("error", "Error al cargar formulario: " + e.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, res);
        }
    }

    private void guardar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            LocalDate fecha = LocalDate.parse(req.getParameter("fecha"));
            String problema = req.getParameter("problema");
            String diagnostico = req.getParameter("diagnostico");
            String trabajo = req.getParameter("trabajo");
            Integer idVehiculo = Integer.parseInt(req.getParameter("vehiculo"));
            Integer idConductor = Integer.parseInt(req.getParameter("conductor"));
            Integer idTecnico = Integer.parseInt(req.getParameter("tecnico"));

            Vehiculo v = vehiculoDAO.obtenerPorId(idVehiculo);
            Conductor c = conductorDAO.obtenerPorId(idConductor);
            Tecnico t = tecnicoDAO.obtenerPorId(idTecnico);

            Mantenimiento m = new Mantenimiento(fecha, problema, diagnostico, trabajo, v, c, t);
            mantenimientoDAO.guardar(m);

            res.sendRedirect(req.getContextPath() + "/MantenimientoServlet");
        } catch (Exception e) {
            System.err.println("Error en guardar: " + e.getMessage());
            e.printStackTrace();
            req.setAttribute("error", "Error al guardar: " + e.getMessage());
            try {
                nuevo(req, res);
            } catch (ServletException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void actualizar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Integer id = Integer.parseInt(req.getParameter("id"));
            LocalDate fecha = LocalDate.parse(req.getParameter("fecha"));
            String problema = req.getParameter("problema");
            String diagnostico = req.getParameter("diagnostico");
            String trabajo = req.getParameter("trabajo");

            // NUEVO: leer los IDs de las relaciones
            Integer idVehiculo = Integer.parseInt(req.getParameter("vehiculo"));
            Integer idConductor = Integer.parseInt(req.getParameter("conductor"));
            Integer idTecnico = Integer.parseInt(req.getParameter("tecnico"));

            Mantenimiento m = mantenimientoDAO.obtenerPorId(id);
            if (m == null) {
                req.setAttribute("error", "Mantenimiento no encontrado");
                res.sendRedirect(req.getContextPath() + "/MantenimientoServlet");
                return;
            }

            m.setFecha(fecha);
            m.setProblema(problema);
            m.setDiagnostico(diagnostico);
            m.setTrabajoRecibido(trabajo);

            // NUEVO: actualizar las relaciones
            Vehiculo v = vehiculoDAO.obtenerPorId(idVehiculo);
            Conductor c = conductorDAO.obtenerPorId(idConductor);
            Tecnico t = tecnicoDAO.obtenerPorId(idTecnico);

            m.setVehiculo(v);
            m.setConductor(c);
            m.setTecnico(t);

            mantenimientoDAO.actualizar(m);

            res.sendRedirect(req.getContextPath() + "/MantenimientoServlet");
        } catch (Exception e) {
            System.err.println("Error en actualizar: " + e.getMessage());
            req.setAttribute("error", "Error al actualizar: " + e.getMessage());
            res.sendRedirect(req.getContextPath() + "/MantenimientoServlet");
        }
    }

    private void eliminar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Integer id = Integer.parseInt(req.getParameter("id"));
            mantenimientoDAO.eliminar(id);
            res.sendRedirect(req.getContextPath() + "/MantenimientoServlet");
        } catch (Exception e) {
            System.err.println("Error en eliminar: " + e.getMessage());
            req.setAttribute("error", "Error al eliminar: " + e.getMessage());
            try {
                listar(req, res);
            } catch (ServletException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void filtrarMarca(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            String marca = req.getParameter("marca");
            List<Mantenimiento> mantenimientos = mantenimientoDAO.filtrarPorMarca(marca);
            List<String> marcas = vehiculoDAO.obtenerMarcas();
            List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();

            req.setAttribute("mantenimientos", mantenimientos);
            req.setAttribute("marcas", marcas);
            req.setAttribute("tecnicos", tecnicos);
            req.setAttribute("marcaFiltro", marca);

            req.getRequestDispatcher("/listar_mantenimientos.jsp").forward(req, res);
        } catch (Exception e) {
            System.err.println("Error en filtrarMarca: " + e.getMessage());
            req.setAttribute("error", "Error al filtrar: " + e.getMessage());
            try {
                listar(req, res);
            } catch (ServletException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void filtrarTecnico(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Integer idTecnico = Integer.parseInt(req.getParameter("tecnico"));
            Tecnico t = tecnicoDAO.obtenerPorId(idTecnico);
            List<Mantenimiento> mantenimientos = mantenimientoDAO.filtrarPorTecnico(t);
            List<String> marcas = vehiculoDAO.obtenerMarcas();
            List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();

            req.setAttribute("mantenimientos", mantenimientos);
            req.setAttribute("marcas", marcas);
            req.setAttribute("tecnicos", tecnicos);
            req.setAttribute("tecnicoFiltro", t);

            req.getRequestDispatcher("/listar_mantenimientos.jsp").forward(req, res);
        } catch (Exception e) {
            System.err.println("Error en filtrarTecnico: " + e.getMessage());
            req.setAttribute("error", "Error al filtrar: " + e.getMessage());
            try {
                listar(req, res);
            } catch (ServletException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void historialVehiculo(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Integer idVehiculo = Integer.parseInt(req.getParameter("vehiculo"));
            Vehiculo v = vehiculoDAO.obtenerPorId(idVehiculo);
            List<Mantenimiento> mantenimientos = mantenimientoDAO.obtenerHistorialVehiculo(idVehiculo);

            req.setAttribute("vehiculo", v);
            req.setAttribute("mantenimientos", mantenimientos);
            req.setAttribute("cantidadMantenimientos", mantenimientos.size());

            req.getRequestDispatcher("/historial_vehiculo.jsp").forward(req, res);
        } catch (Exception e) {
            System.err.println("Error en historialVehiculo: " + e.getMessage());
            req.setAttribute("error", "Error al cargar historial: " + e.getMessage());
            try {
                listar(req, res);
            } catch (ServletException ex) {
                ex.printStackTrace();
            }
        }
    }
}
