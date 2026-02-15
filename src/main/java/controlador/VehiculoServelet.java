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
import modelo.Vehiculo;
import modeloDao.VehiculoDAO;
import modeloDao.HibernateUtil;

/**
 * Servlet para gestión completa de vehículos
 * Patrón de diseño: MVC con sistema de acciones
 */
@WebServlet(name = "VehiculoServelet", urlPatterns = {"/VehiculoServelet"})
public class VehiculoServelet extends HttpServlet {
    
    private VehiculoDAO vehiculoDAO;

    /**
     * Inicialización del servlet
     */
    @Override
    public void init() {
        try {
            System.out.println("=== Inicializando VehiculoServelet ===");
            vehiculoDAO = new VehiculoDAO(HibernateUtil.getEntityManagerFactory());
            System.out.println("✓ VehiculoDAO inicializado correctamente");
        } catch (Exception e) {
            System.err.println("✗ Error inicializando VehiculoDAO: " + e.getMessage());
            throw new RuntimeException("Error inicializando VehiculoDAO", e);
        }
    }

    /**
     * PUNTO DE ENTRADA PRINCIPAL - Router de acciones
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if (accion == null || accion.trim().isEmpty()) {
            accion = "listar";
        }
        
        System.out.println(">>> Acción solicitada: " + accion);

        try {
            switch (accion) {
                case "listar":
                    listarVehiculos(request, response);
                    break;
                    
                case "obtenerPorId":
                    obtenerVehiculoPorId(request, response);
                    break;
                    
                case "filtrar":
                    filtrarVehiculos(request, response);
                    break;
                    
                default:
                    System.out.println("⚠ Acción no reconocida: " + accion);
                    response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
                    break;
            }
        } catch (NumberFormatException e) {
            System.err.println("✗ Error de formato numérico: " + e.getMessage());
            request.getSession().setAttribute("mensajeError", "ID o año inválido.");
            response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
        } catch (Exception e) {
            System.err.println("✗ Error en processRequest: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("mensaje", "Error: " + e.getMessage());
            request.getRequestDispatcher("/Vistas/Vehiculos.jsp").forward(request, response);
        }
    }

    /**
     * LISTAR - Muestra todos los vehículos
     */
    private void listarVehiculos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println(">>> Listando todos los vehículos");
        
        List<Vehiculo> lista = vehiculoDAO.obtenerTodos();
        request.setAttribute("listaVehiculos", lista);
        
        System.out.println("✓ Encontrados " + lista.size() + " vehículos");
        
        request.getRequestDispatcher("/Vistas/Vehiculos.jsp").forward(request, response);
    }

    /**
     * OBTENER POR ID - Obtiene un vehículo específico
     */
    private void obtenerVehiculoPorId(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String tipo = request.getParameter("tipo");
        Integer pkVehiculo = Integer.parseInt(request.getParameter("pkVehiculo"));
        
        System.out.println(">>> Obteniendo vehículo ID: " + pkVehiculo + " para: " + tipo);
        
        Vehiculo vehiculo = vehiculoDAO.obtenerPorId(pkVehiculo);
        
        if (vehiculo != null) {
            List<Vehiculo> lista = vehiculoDAO.obtenerTodos();
            request.setAttribute("listaVehiculos", lista);
            request.setAttribute("vehiculo", vehiculo);
            request.setAttribute("tipo", tipo);
            
            System.out.println("✓ Vehículo encontrado: " + vehiculo.getPlaca());
        } else {
            System.out.println("✗ Vehículo no encontrado con ID: " + pkVehiculo);
            request.getSession().setAttribute("mensajeError", "Vehículo no encontrado.");
        }
        
        request.getRequestDispatcher("/Vistas/Vehiculos.jsp").forward(request, response);
    }

    /**
     * FILTRAR - Filtra vehículos por diferentes criterios
     */
    private void filtrarVehiculos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String criterio = request.getParameter("criterio");
        String busqueda = request.getParameter("busqueda");
        
        System.out.println(">>> Filtrando por: " + criterio + " = '" + busqueda + "'");
        
        List<Vehiculo> listaFiltrada;

        if (busqueda == null || busqueda.trim().isEmpty()) {
            listaFiltrada = vehiculoDAO.obtenerTodos();
            System.out.println("⚠ Búsqueda vacía, mostrando todos");
        } else {
            switch (criterio) {
                case "placa":
                    System.out.println("  - Búsqueda parcial por placa");
                    listaFiltrada = vehiculoDAO.buscarPorPlacaParcial(busqueda);
                    break;
                    
                case "marca":
                    System.out.println("  - Búsqueda parcial por marca");
                    listaFiltrada = vehiculoDAO.buscarPorMarca(busqueda);
                    break;
                    
                case "modelo":
                    System.out.println("  - Búsqueda parcial por modelo");
                    listaFiltrada = vehiculoDAO.buscarPorModelo(busqueda);
                    break;
                    
                case "anio":
                    System.out.println("  - Búsqueda por año");
                    try {
                        Integer anio = Integer.parseInt(busqueda);
                        listaFiltrada = vehiculoDAO.buscarPorAnio(anio);
                    } catch (NumberFormatException e) {
                        System.out.println("  ✗ Año inválido: " + busqueda);
                        listaFiltrada = List.of();
                    }
                    break;
                    
                case "id":
                    System.out.println("  - Búsqueda por ID");
                    try {
                        Vehiculo veh = vehiculoDAO.obtenerPorId(Integer.parseInt(busqueda));
                        listaFiltrada = veh != null ? List.of(veh) : List.of();
                    } catch (NumberFormatException e) {
                        System.out.println("  ✗ ID inválido: " + busqueda);
                        listaFiltrada = List.of();
                    }
                    break;
                    
                default:
                    System.out.println("  ⚠ Criterio no reconocido: " + criterio);
                    listaFiltrada = vehiculoDAO.obtenerTodos();
                    break;
            }
        }

        System.out.println("✓ Encontrados " + listaFiltrada.size() + " vehículo(s)");

        request.setAttribute("listaVehiculos", listaFiltrada);
        request.setAttribute("criterioActual", criterio);
        request.setAttribute("busquedaActual", busqueda);
        request.getRequestDispatcher("/Vistas/Vehiculos.jsp").forward(request, response);
    }

    /**
     * MÉTODO doGet - Delega a processRequest
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * MÉTODO doPost - Maneja operaciones de modificación
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        System.out.println(">>> Acción POST solicitada: " + accion);

        try {
            switch (accion) {
                case "guardar":
                    guardarVehiculo(request, response);
                    break;
                    
                case "actualizar":
                    actualizarVehiculo(request, response);
                    break;
                    
                case "eliminar":
                    eliminarVehiculo(request, response);
                    break;
                    
                default:
                    processRequest(request, response);
                    break;
            }
        } catch (NumberFormatException e) {
            System.err.println("✗ Error de formato numérico: " + e.getMessage());
            request.getSession().setAttribute("mensajeError", "Datos inválidos.");
            response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
        } catch (Exception e) {
            System.err.println("✗ Error en doPost: " + e.getMessage());
            e.printStackTrace();
            request.getSession().setAttribute("mensajeError", "Error: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
        }
    }

    /**
     * GUARDAR - Crea un nuevo vehículo
     */
    private void guardarVehiculo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String placa = request.getParameter("placa").toUpperCase();
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");
        Integer anio = Integer.parseInt(request.getParameter("anio"));

        System.out.println(">>> Guardando nuevo vehículo: " + placa);

        if (vehiculoDAO.existePlaca(placa)) {
            System.out.println("✗ Placa ya existe: " + placa);
            request.getSession().setAttribute("mensajeError", "La placa ya existe.");
            response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
            return;
        }

        Vehiculo nuevo = new Vehiculo();
        nuevo.setPlaca(placa);
        nuevo.setMarca(marca);
        nuevo.setModelo(modelo);
        nuevo.setAnio(anio);

        vehiculoDAO.guardar(nuevo);
        
        System.out.println("✓ Vehículo guardado exitosamente");
        
        request.getSession().setAttribute("mensajeExito", "Vehículo guardado exitosamente.");
        response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
    }

    /**
     * ACTUALIZAR - Modifica un vehículo existente
     */
    private void actualizarVehiculo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Integer id = Integer.parseInt(request.getParameter("id"));
        String placa = request.getParameter("placa").toUpperCase();
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");
        Integer anio = Integer.parseInt(request.getParameter("anio"));

        System.out.println(">>> Actualizando vehículo ID: " + id);

        if (vehiculoDAO.existePlacaExcepto(placa, id)) {
            System.out.println("✗ Placa ya existe en otro registro: " + placa);
            request.getSession().setAttribute("mensajeError", "La placa ya existe en otro registro.");
            response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
            return;
        }

        Vehiculo existing = vehiculoDAO.obtenerPorId(id);
        
        if (existing != null) {
            existing.setPlaca(placa);
            existing.setMarca(marca);
            existing.setModelo(modelo);
            existing.setAnio(anio);
            
            vehiculoDAO.actualizar(existing);
            
            System.out.println("✓ Vehículo actualizado exitosamente");
            
            request.getSession().setAttribute("mensajeExito", "Vehículo actualizado exitosamente.");
        } else {
            System.out.println("✗ Vehículo no encontrado con ID: " + id);
            request.getSession().setAttribute("mensajeError", "Vehículo no encontrado.");
        }

        response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
    }

    /**
     * ELIMINAR - Los vehículos no se eliminan
     */
    private void eliminarVehiculo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println("⚠ Intento de eliminación de vehículo - operación no permitida");
        
        request.getSession().setAttribute("mensajeError", "Los vehículos no pueden ser eliminados.");
        response.sendRedirect(request.getContextPath() + "/VehiculoServelet?accion=listar");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestión completa de vehículos";
    }
}