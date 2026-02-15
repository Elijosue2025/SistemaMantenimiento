/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Tecnico;
import modeloDao.TecnicoDAO;
import modeloDao.HibernateUtil;

@WebServlet(name = "TecnicoServelet", urlPatterns = {"/TecnicoServelet"})
public class TecnicoServelet extends HttpServlet {
    
    private TecnicoDAO tecnicoDAO;

    @Override
    public void init() {
        try {
            tecnicoDAO = new TecnicoDAO(HibernateUtil.getEntityManagerFactory());
        } catch (Exception e) {
            throw new RuntimeException("Error inicializando TecnicoDAO", e);
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "listar":
                    listarTecnicos(request, response);
                    break;
                case "obtenerPorId":
                    obtenerTecnicoPorId(request, response);
                    break;
                case "filtrar":
                    filtrarTecnicos(request, response);
                    break;
                case "activar":
                    activarTecnico(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
                    break;
            }
        } catch (Exception e) {
            request.setAttribute("mensaje", "Error: " + e.getMessage());
            request.getRequestDispatcher("/Vistas/Tecnicos.jsp").forward(request, response);
        }
    }

    private void listarTecnicos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Tecnico> lista = tecnicoDAO.obtenerTodos();
        request.setAttribute("listaTecnicos", lista);
        request.getRequestDispatcher("/Vistas/Tecnicos.jsp").forward(request, response);
    }

    private void obtenerTecnicoPorId(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = request.getParameter("tipo");
        Integer pkTecnico = Integer.parseInt(request.getParameter("pkTecnico"));
        Tecnico tecnico = tecnicoDAO.obtenerPorId(pkTecnico);
        
        List<Tecnico> lista = tecnicoDAO.obtenerTodos();
        request.setAttribute("listaTecnicos", lista);
        request.setAttribute("tecnico", tecnico);
        request.setAttribute("tipo", tipo);
        request.getRequestDispatcher("/Vistas/Tecnicos.jsp").forward(request, response);
    }

    private void filtrarTecnicos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String criterio = request.getParameter("criterio");
        String busqueda = request.getParameter("busqueda");
        List<Tecnico> listaFiltrada;

        if (busqueda == null || busqueda.trim().isEmpty()) {
            listaFiltrada = tecnicoDAO.obtenerTodos();
        } else {
            switch (criterio) {
                case "cedulaRuc":
                    // Búsqueda exacta por cédula/RUC
                    Tecnico tec = tecnicoDAO.obtenerPorCedulaRuc(busqueda);
                    listaFiltrada = tec != null ? List.of(tec) : List.of();
                    break;
                    
                case "razonSocial":
                    // Búsqueda parcial por razón social (LIKE)
                    listaFiltrada = tecnicoDAO.buscarPorRazonSocial(busqueda);
                    break;
                    
                case "correo":
                    // Búsqueda parcial por correo (LIKE)
                    listaFiltrada = tecnicoDAO.buscarPorCorreo(busqueda);
                    break;
                    
                case "direccion":
                    // Búsqueda parcial por dirección (LIKE)
                    listaFiltrada = tecnicoDAO.buscarPorDireccion(busqueda);
                    break;
                    
                case "estado":
                    // Filtro por estado (activo/inactivo)
                    boolean activo = busqueda.toLowerCase().contains("activo");
                    listaFiltrada = tecnicoDAO.obtenerTodos().stream()
                            .filter(t -> t.getActivo() != null && t.getActivo() == activo)
                            .toList();
                    break;
                    
                case "id":
                    // Búsqueda por ID
                    try {
                        Tecnico tecId = tecnicoDAO.obtenerPorId(Integer.parseInt(busqueda));
                        listaFiltrada = tecId != null ? List.of(tecId) : List.of();
                    } catch (NumberFormatException e) {
                        listaFiltrada = List.of();
                    }
                    break;
                    
                default:
                    listaFiltrada = tecnicoDAO.obtenerTodos();
                    break;
            }
        }

        request.setAttribute("listaTecnicos", listaFiltrada);
        request.setAttribute("criterioActual", criterio);
        request.setAttribute("busquedaActual", busqueda);
        request.getRequestDispatcher("/Vistas/Tecnicos.jsp").forward(request, response);
    }

    private void activarTecnico(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer pkTecnico = Integer.parseInt(request.getParameter("pkTecnico"));
        tecnicoDAO.activar(pkTecnico);
        request.getSession().setAttribute("mensajeExito", "Técnico activado exitosamente.");
        response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        try {
            switch (accion) {
                case "guardar":
                    guardarTecnico(request, response);
                    break;
                case "actualizar":
                    actualizarTecnico(request, response);
                    break;
                case "eliminar":
                    eliminarTecnico(request, response);
                    break;
                default:
                    processRequest(request, response);
                    break;
            }
        } catch (Exception e) {
            request.getSession().setAttribute("mensajeError", "Error: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
        }
    }

    private void guardarTecnico(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String cedulaRuc = request.getParameter("cedulaRuc");

        if (tecnicoDAO.existeCedulaRuc(cedulaRuc)) {
            request.getSession().setAttribute("mensajeError", "La cédula/RUC ya existe.");
            response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
            return;
        }

        Tecnico nuevo = new Tecnico();
        nuevo.setCedulaRuc(cedulaRuc);
        nuevo.setRazonSocial(request.getParameter("razonSocial"));
        nuevo.setCorreo(request.getParameter("correo"));
        nuevo.setDireccion(request.getParameter("direccion"));
        nuevo.setActivo(true);

        tecnicoDAO.guardar(nuevo);
        request.getSession().setAttribute("mensajeExito", "Técnico guardado exitosamente.");
        response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
    }

    private void actualizarTecnico(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        String cedulaRucUp = request.getParameter("cedulaRuc");

        if (tecnicoDAO.existeCedulaRucExcepto(cedulaRucUp, id)) {
            request.getSession().setAttribute("mensajeError", "La cédula/RUC ya existe en otro registro.");
            response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
            return;
        }

        Tecnico existing = tecnicoDAO.obtenerPorId(id);
        if (existing != null) {
            existing.setCedulaRuc(cedulaRucUp);
            existing.setRazonSocial(request.getParameter("razonSocial"));
            existing.setCorreo(request.getParameter("correo"));
            existing.setDireccion(request.getParameter("direccion"));
            existing.setActivo(Boolean.parseBoolean(request.getParameter("activo")));
            tecnicoDAO.actualizar(existing);
            request.getSession().setAttribute("mensajeExito", "Técnico actualizado exitosamente.");
        }

        response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
    }

    private void eliminarTecnico(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer idTecnico = Integer.parseInt(request.getParameter("id"));
        tecnicoDAO.desactivar(idTecnico);
        request.getSession().setAttribute("mensajeExito", "Técnico desactivado exitosamente.");
        response.sendRedirect(request.getContextPath() + "/TecnicoServelet?accion=listar");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestión de técnicos con eliminación lógica";
    }
}