/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Conductor;
import modeloDao.ConductorDAO;
import modeloDao.HibernateUtil;

import java.util.stream.Collectors;

public class ConductorServlet extends HttpServlet {
    private ConductorDAO conductorDAO;

    @Override
    public void init() {
        try {
            conductorDAO = new ConductorDAO(HibernateUtil.getEntityManagerFactory());
        } catch (Exception e) {
            throw new RuntimeException("Error inicializando Hibernate", e);
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
            case "filtrar":
                filtrarOListar(request, response);
                break;
            case "obtenerPorId":
                obtenerPorId(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/ConductorServlet?accion=listar");
                break;
        }
    }

    private void filtrarOListar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String criterio = request.getParameter("criterio");
        String busqueda = request.getParameter("busqueda");
        List<Conductor> listaConductores;

        if (criterio == null || busqueda == null || busqueda.trim().isEmpty()) {
            listaConductores = conductorDAO.obtenerTodos();
        } else {
            switch (criterio) {
                case "cedula":
                    Conductor cond = conductorDAO.obtenerPorCedula(busqueda);
                    listaConductores = cond != null ? Collections.singletonList(cond) : Collections.emptyList();
                    break;
                case "nombre":
                case "apellido":
                    listaConductores = conductorDAO.buscarPorNombre(busqueda);
                    break;
                case "telefono":
                    listaConductores = conductorDAO.obtenerTodos().stream()
                            .filter(c -> c.getTelefono() != null && c.getTelefono().contains(busqueda))
                            .collect(Collectors.toList());
                    break;
                case "id":
                    try {
                        Integer id = Integer.parseInt(busqueda);
                        Conductor condId = conductorDAO.obtenerPorId(id);
                        listaConductores = condId != null ? Collections.singletonList(condId) : Collections.emptyList();
                    } catch (NumberFormatException e) {
                        listaConductores = Collections.emptyList();
                    }
                    break;
                default:
                    listaConductores = Collections.emptyList();
                    break;
            }
        }

        request.setAttribute("listaConductores", listaConductores);
        request.getRequestDispatcher("/Vistas/Conductor.jsp").forward(request, response);
    }

    private void obtenerPorId(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = request.getParameter("tipo");
        Integer pkConductor = Integer.valueOf(request.getParameter("pkConductor"));
        Conductor conductor = conductorDAO.obtenerPorId(pkConductor);
        request.setAttribute("conductor", conductor);
        request.setAttribute("tipo", tipo);
        request.getRequestDispatcher("/Vistas/Conductor.jsp").forward(request, response);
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

        switch (accion) {
            case "guardar":
                String cedula = request.getParameter("cedula");
                if (conductorDAO.existeCedula(cedula)) {
                    request.setAttribute("mensaje", "La cédula ya existe.");
                    filtrarOListar(request, response);
                    break;
                }
                Conductor nuevo = new Conductor();
                nuevo.setCedula(cedula);
                nuevo.setNombre(request.getParameter("nombre"));
                nuevo.setApellido(request.getParameter("apellido"));
                nuevo.setTelefono(request.getParameter("telefono"));
                conductorDAO.guardar(nuevo);
                response.sendRedirect(request.getContextPath() + "/ConductorServlet?accion=listar");
                break;

            case "actualizar":
                Integer id = Integer.parseInt(request.getParameter("id"));
                String cedulaUp = request.getParameter("cedula");
                if (conductorDAO.existeCedulaExcepto(cedulaUp, id)) {
                    request.setAttribute("mensaje", "La cédula ya existe en otro registro.");
                    filtrarOListar(request, response);
                    break;
                }
                Conductor existing = conductorDAO.obtenerPorId(id);
                if (existing != null) {
                    existing.setCedula(cedulaUp);
                    existing.setNombre(request.getParameter("nombre"));
                    existing.setApellido(request.getParameter("apellido"));
                    existing.setTelefono(request.getParameter("telefono"));
                    conductorDAO.actualizar(existing);
                }
                response.sendRedirect(request.getContextPath() + "/ConductorServlet?accion=listar");
                break;

            case "eliminar":
                request.setAttribute("mensaje", "Los conductores no pueden ser eliminados.");
                filtrarOListar(request, response);
                break;

            default:
                filtrarOListar(request, response);
                break;
        }
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestión de conductores";
    }
}