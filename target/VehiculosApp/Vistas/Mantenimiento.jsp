<%--
  Document: mantenimientos
  Author: Josué (Rey de Cayambe)
--%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="modelo.MantenimientoDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Locale" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="modelo.Vehiculo" %>
<%@ page import="modelo.Conductor" %>
<%@ page import="modelo.Tecnico" %>
<%@ page import="modelo.Mantenimiento" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Mantenimientos</title>

        <!-- Tus estilos originales (mantengo duplicados) -->
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
        <link href="${pageContext.request.contextPath}/Estilos/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/Estilos/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link href="../Estilos/CSS/BUSCADOR2.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/Estilos/CSS/EstilosFTablas.css" rel="stylesheet" type="text/css"/>
        <!-- Scripts -->
        <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/ModalDocente.js" type="text/javascript"></script>
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/Modal1.js" type="text/javascript"></script>
        <script src="${pageContext.request.contextPath}/ESTILOS/Javascript/Modal.js" type="text/javascript"></script>

        
        <!-- Script para cargar datos al seleccionar -->
        <script>
            function cargarDatosVehiculo(select, prefix) {
                const selected = select.options[select.selectedIndex];
                document.getElementById(prefix + 'placa').value = selected.dataset.placa || '';
                document.getElementById(prefix + 'marca').value = selected.dataset.marca || '';
                document.getElementById(prefix + 'modelo').value = selected.dataset.modelo || '';
                document.getElementById(prefix + 'anio').value = selected.dataset.anio || '';
            }

            function cargarDatosConductor(select, prefix) {
                const selected = select.options[select.selectedIndex];
                document.getElementById(prefix + 'cedula').value = selected.dataset.cedula || '';
                document.getElementById(prefix + 'nombre').value = selected.dataset.nombre || '';
                document.getElementById(prefix + 'apellido').value = selected.dataset.apellido || '';
                document.getElementById(prefix + 'telefono').value = selected.dataset.telefono || '';
            }

            function cargarDatosTecnico(select, prefix) {
                const selected = select.options[select.selectedIndex];
                document.getElementById(prefix + 'ruc').value = selected.dataset.ruc || '';
                document.getElementById(prefix + 'razon').value = selected.dataset.razon || '';
                document.getElementById(prefix + 'correo').value = selected.dataset.correo || '';
                document.getElementById(prefix + 'direccion').value = selected.dataset.direccion || '';
            }
        </script>
    </head>
    <body>
        <h1>Registro de Mantenimientos</h1>

        <div class="button-container">
            <button class="add-button" onclick="mostrarModal('IngresarMantenimiento')">
                <i class="fas fa-plus"></i> Agregar Mantenimiento
            </button>
        </div>

        <!-- Buscador por problema -->
        <div class="search">
            <form action="${pageContext.request.contextPath}/MantenimientoServlet?action=buscarPorProblema" method="get">
                <input type="text" name="busquedaProblema" placeholder="Buscar por problema..." class="form-control d-inline-block w-auto">
                <button type="submit" class="search-button">
                    <i class="fas fa-search"></i> Buscar
                </button>
            </form>
        </div>

        <br><br>

        <%
            List<MantenimientoDTO> mantenimientos = (List<MantenimientoDTO>) request.getAttribute("mantenimientos");
            if (mantenimientos != null && !mantenimientos.isEmpty()) {
        %>
        <!-- Mensaje de ayuda para scroll -->
        <div class="scroll-hint">
            <i class="fas fa-arrows-alt-h"></i> 
            <strong>Desliza horizontalmente para ver más columnas →</strong>
        </div>
        <% } %>

        <!-- Tabla con scroll horizontal -->
        <div class="Tablas">
            <table>
                <thead>
                    <tr>
                        <th>Nº</th>
                        <th>Fecha</th>
                        <th>Problema</th>
                        <th>Diagnóstico</th>
                        <th>Trabajo</th>
                        <th>Placa</th>
                        <th>Marca</th>
                        <th>Modelo</th>
                        <th>Año</th>
                        <th>Cédula Conductor</th>
                        <th>Nombre Conductor</th>
                        <th>Apellido Conductor</th>
                        <th>Teléfono Conductor</th>
                        <th>RUC Técnico</th>
                        <th>Razón Social Técnico</th>
                        <th>Correo Técnico</th>
                        <th>Dirección Técnico</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        if (mantenimientos != null && !mantenimientos.isEmpty()) {
                            int i = 1;
                            for (MantenimientoDTO m : mantenimientos) {
                    %>
                    <tr>
                        <td><%= i++%></td>
                        <td><%= m.getFecha() != null ? m.getFecha().format(formatter) : "N/A"%></td>
                        <td><%= m.getProblema() != null ? m.getProblema() : "N/A"%></td>
                        <td><%= m.getDiagnostico() != null ? m.getDiagnostico() : "N/A"%></td>
                        <td><%= m.getTrabajoRecibido() != null ? m.getTrabajoRecibido() : "N/A"%></td>
                        <td><%= m.getPlaca() != null ? m.getPlaca() : "N/A"%></td>
                        <td><%= m.getMarca() != null ? m.getMarca() : "N/A"%></td>
                        <td><%= m.getModelo() != null ? m.getModelo() : "N/A"%></td>
                        <td><%= m.getAnio() != null ? m.getAnio() : "N/A"%></td>
                        <td><%= m.getCedulaConductor() != null ? m.getCedulaConductor() : "N/A"%></td>
                        <td><%= m.getNombreConductor() != null ? m.getNombreConductor() : "N/A"%></td>
                        <td><%= m.getApellidoConductor() != null ? m.getApellidoConductor() : "N/A"%></td>
                        <td><%= m.getTelefonoConductor() != null ? m.getTelefonoConductor() : "N/A"%></td>
                        <td><%= m.getCedulaRucTecnico() != null ? m.getCedulaRucTecnico() : "N/A"%></td>
                        <td><%= m.getRazonSocialTecnico() != null ? m.getRazonSocialTecnico() : "N/A"%></td>
                        <td><%= m.getCorreoTecnico() != null ? m.getCorreoTecnico() : "N/A"%></td>
                        <td><%= m.getDireccionTecnico() != null ? m.getDireccionTecnico() : "N/A"%></td>
                        <td class="text-center">
                            <div class="button-container">
                                <a class="permission-button" href="${pageContext.request.contextPath}/MantenimientoServlet?action=editar&id=<%= m.getIdMantenimiento()%>">
                                    <i class="fas fa-edit"></i> Actualizar
                                </a>
                                <a class="cancel-button" href="${pageContext.request.contextPath}/MantenimientoServlet?action=eliminar&id=<%= m.getIdMantenimiento()%>">
                                    <i class="fas fa-trash"></i> Eliminar
                                </a>
                            </div>
                        </td>
                    </tr>
                    <%
                        }
                    } else {
                    %>
                    <tr>
                        <td colspan="18" style="text-align: center; padding: 50px;">
                            <i class="fas fa-inbox" style="font-size: 48px; color: #ccc;"></i>
                            <br><br>
                            <strong>No hay mantenimientos registrados actualmente</strong><br>
                            <a class="btn" href="${pageContext.request.contextPath}/MantenimientoServlet?action=listar">
                                <i class="fas fa-list"></i> <strong>Ver todos los mantenimientos</strong>
                            </a>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>

        <!-- Modal para Ingresar Mantenimiento -->
        <div id="IngresarMantenimiento" class="modal">
            <form action="${pageContext.request.contextPath}/MantenimientoServlet" method="POST" autocomplete="off">
                <br>
                <strong><h3>Ingreso de Mantenimiento</h3></strong>
                <br>
                <div class="form-group">
                    <label><strong>Fecha</strong></label>
                    <input type="date" class="form-control" name="fecha" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Problema</strong></label>
                    <textarea class="form-control" name="problema" required rows="3"></textarea>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Diagnóstico</strong></label>
                    <textarea class="form-control" name="diagnostico" required rows="3"></textarea>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Trabajo Realizado</strong></label>
                    <textarea class="form-control" name="trabajo" required rows="3"></textarea>
                </div>
                <br>
                <!-- Vehículo -->
                <div class="form-group">
                    <label><strong>Vehículo</strong></label>
                    <select class="form-control" name="vehiculo" required onchange="cargarDatosVehiculo(this, 'v_')">
                        <option value="">-- Seleccione vehículo --</option>
                        <% List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculos");
                            if (vehiculos != null) {
                                for (Vehiculo v : vehiculos) {%>
                        <option value="<%= v.getId()%>" 
                                data-placa="<%= v.getPlaca()%>" 
                                data-marca="<%= v.getMarca()%>" 
                                data-modelo="<%= v.getModelo()%>" 
                                data-anio="<%= v.getAnio()%>">
                            <%= v.getPlaca()%> - <%= v.getMarca()%> <%= v.getModelo()%>
                        </option>
                        <% }
                            } %>
                    </select>
                </div>
                <div class="row">
                    <div class="col-md-3">
                        <input type="text" id="v_placa" class="form-control" readonly placeholder="Placa">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="v_marca" class="form-control" readonly placeholder="Marca">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="v_modelo" class="form-control" readonly placeholder="Modelo">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="v_anio" class="form-control" readonly placeholder="Año">
                    </div>
                </div>
                <br>
                <!-- Conductor -->
                <div class="form-group">
                    <label><strong>Conductor</strong></label>
                    <select class="form-control" name="conductor" required onchange="cargarDatosConductor(this, 'c_')">
                        <option value="">-- Seleccione conductor --</option>
                        <% List<Conductor> conductores = (List<Conductor>) request.getAttribute("conductores");
                            if (conductores != null) {
                                for (Conductor c : conductores) {%>
                        <option value="<%= c.getId()%>" 
                                data-cedula="<%= c.getCedula()%>" 
                                data-nombre="<%= c.getNombre()%>" 
                                data-apellido="<%= c.getApellido()%>" 
                                data-telefono="<%= c.getTelefono()%>">
                            <%= c.getCedula()%> - <%= c.getNombre()%> <%= c.getApellido()%>
                        </option>
                        <% }
                            } %>
                    </select>
                </div>
                <div class="row">
                    <div class="col-md-3">
                        <input type="text" id="c_cedula" class="form-control" readonly placeholder="Cédula">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="c_nombre" class="form-control" readonly placeholder="Nombre">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="c_apellido" class="form-control" readonly placeholder="Apellido">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="c_telefono" class="form-control" readonly placeholder="Teléfono">
                    </div>
                </div>
                <br>
                <!-- Técnico -->
                <div class="form-group">
                    <label><strong>Técnico</strong></label>
                    <select class="form-control" name="tecnico" required onchange="cargarDatosTecnico(this, 't_')">
                        <option value="">-- Seleccione técnico --</option>
                        <% List<Tecnico> tecnicos = (List<Tecnico>) request.getAttribute("tecnicos");
                            if (tecnicos != null) {
                                for (Tecnico t : tecnicos) {%>
                        <option value="<%= t.getId()%>" 
                                data-ruc="<%= t.getCedulaRuc()%>" 
                                data-razon="<%= t.getRazonSocial()%>" 
                                data-correo="<%= t.getCorreo()%>" 
                                data-direccion="<%= t.getDireccion()%>">
                            <%= t.getRazonSocial()%>
                        </option>
                        <% }
                            } %>
                    </select>
                </div>
                <div class="row">
                    <div class="col-md-3">
                        <input type="text" id="t_ruc" class="form-control" readonly placeholder="RUC">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="t_razon" class="form-control" readonly placeholder="Razón Social">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="t_correo" class="form-control" readonly placeholder="Correo">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="t_direccion" class="form-control" readonly placeholder="Dirección">
                    </div>
                </div>
                <br>
                <div class="SaveCanbutton">
                    <button type="button" onclick="cerrarModal('IngresarMantenimiento')" class="actualizar-button">Cancelar</button>
                    <button type="submit" class="permission-button" name="action" value="guardar">Guardar</button>
                </div>
            </form>
        </div>

        <!-- Modal para Actualizar Mantenimiento -->
        <%
            Mantenimiento mantenimiento = (Mantenimiento) request.getAttribute("mantenimiento");
            if (mantenimiento != null && "editar".equals(request.getAttribute("action"))) {
        %>
        <div id="ActualizarMantenimiento" class="modal" style="display:block">
            <form action="${pageContext.request.contextPath}/MantenimientoServlet" method="POST" autocomplete="off">
                <br>
                <strong><h3>Actualizar Mantenimiento</h3></strong>
                <input type="hidden" name="id" value="<%= mantenimiento.getId()%>">
                <div class="form-group">
                    <label><strong>Fecha</strong></label>
                    <input type="date" class="form-control" name="fecha" value="<%= mantenimiento.getFecha()%>" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Problema</strong></label>
                    <textarea class="form-control" name="problema" required rows="3"><%= mantenimiento.getProblema()%></textarea>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Diagnóstico</strong></label>
                    <textarea class="form-control" name="diagnostico" required rows="3"><%= mantenimiento.getDiagnostico()%></textarea>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Trabajo Realizado</strong></label>
                    <textarea class="form-control" name="trabajo" required rows="3"><%= mantenimiento.getTrabajoRecibido()%></textarea>
                </div>
                <br>
                <!-- Vehículo (preseleccionado) -->
                <div class="form-group">
                    <label><strong>Vehículo</strong></label>
                    <select class="form-control" name="vehiculo" required onchange="cargarDatosVehiculo(this, 'v_edit_')">
                        <% List<Vehiculo> vehiculosEdit = (List<Vehiculo>) request.getAttribute("vehiculos");
                            if (vehiculosEdit != null) {
                                for (Vehiculo v : vehiculosEdit) {%>
                        <option value="<%= v.getId()%>" <%= v.getId().equals(mantenimiento.getVehiculo().getId()) ? "selected" : ""%>
                                data-placa="<%= v.getPlaca()%>" 
                                data-marca="<%= v.getMarca()%>" 
                                data-modelo="<%= v.getModelo()%>" 
                                data-anio="<%= v.getAnio()%>">
                            <%= v.getPlaca()%> - <%= v.getMarca()%> <%= v.getModelo()%>
                        </option>
                        <% }
                            } %>
                    </select>
                </div>
                <div class="row">
                    <div class="col-md-3">
                        <input type="text" id="v_edit_placa" class="form-control" readonly placeholder="Placa">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="v_edit_marca" class="form-control" readonly placeholder="Marca">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="v_edit_modelo" class="form-control" readonly placeholder="Modelo">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="v_edit_anio" class="form-control" readonly placeholder="Año">
                    </div>
                </div>
                <br>
                <!-- Conductor (preseleccionado) -->
                <div class="form-group">
                    <label><strong>Conductor</strong></label>
                    <select class="form-control" name="conductor" required onchange="cargarDatosConductor(this, 'c_edit_')">
                        <% List<Conductor> conductoresEdit = (List<Conductor>) request.getAttribute("conductores");
                            if (conductoresEdit != null) {
                                for (Conductor c : conductoresEdit) {%>
                        <option value="<%= c.getId()%>" <%= c.getId().equals(mantenimiento.getConductor().getId()) ? "selected" : ""%>
                                data-cedula="<%= c.getCedula()%>" 
                                data-nombre="<%= c.getNombre()%>" 
                                data-apellido="<%= c.getApellido()%>" 
                                data-telefono="<%= c.getTelefono()%>">
                            <%= c.getCedula()%> - <%= c.getNombre()%> <%= c.getApellido()%>
                        </option>
                        <% }
                            } %>
                    </select>
                </div>
                <div class="row">
                    <div class="col-md-3">
                        <input type="text" id="c_edit_cedula" class="form-control" readonly placeholder="Cédula">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="c_edit_nombre" class="form-control" readonly placeholder="Nombre">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="c_edit_apellido" class="form-control" readonly placeholder="Apellido">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="c_edit_telefono" class="form-control" readonly placeholder="Teléfono">
                    </div>
                </div>
                <br>
                <!-- Técnico (preseleccionado) -->
                <div class="form-group">
                    <label><strong>Técnico</strong></label>
                    <select class="form-control" name="tecnico" required onchange="cargarDatosTecnico(this, 't_edit_')">
                        <% List<Tecnico> tecnicosEdit = (List<Tecnico>) request.getAttribute("tecnicos");
                            if (tecnicosEdit != null) {
                                for (Tecnico t : tecnicosEdit) {%>
                        <option value="<%= t.getId()%>" <%= t.getId().equals(mantenimiento.getTecnico().getId()) ? "selected" : ""%>
                                data-ruc="<%= t.getCedulaRuc()%>" 
                                data-razon="<%= t.getRazonSocial()%>" 
                                data-correo="<%= t.getCorreo()%>" 
                                data-direccion="<%= t.getDireccion()%>">
                            <%= t.getRazonSocial()%>
                        </option>
                        <% }
                            } %>
                    </select>
                </div>
                <div class="row">
                    <div class="col-md-3">
                        <input type="text" id="t_edit_ruc" class="form-control" readonly placeholder="RUC">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="t_edit_razon" class="form-control" readonly placeholder="Razón Social">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="t_edit_correo" class="form-control" readonly placeholder="Correo">
                    </div>
                    <div class="col-md-3">
                        <input type="text" id="t_edit_direccion" class="form-control" readonly placeholder="Dirección">
                    </div>
                </div>
                <br>
                <div class="SaveCanbutton">
                    <button type="button" onclick="cerrarModal('ActualizarMantenimiento')" class="actualizar-button">Cancelar</button>
                    <button type="submit" class="permission-button" name="action" value="actualizar">Guardar</button>
                </div>
            </form>
        </div>
        <%
            }
        %>

        <!-- Mensajes -->
        <%
            String mensaje = (String) request.getAttribute("mensaje");
            if (mensaje != null) {
        %>
        <div class="mensaje error"><%= mensaje%></div>
        <%
            }
        %>

        <div class="overlay" id="overlay"></div>

        <!-- Script para cargar datos al seleccionar (llama la función al cargar si es editar) -->
        <script>
            // Para modal editar – cargar datos al abrir
            window.onload = function () {
                const selectVehiculo = document.querySelector('#ActualizarMantenimiento select[name="vehiculo"]');
                if (selectVehiculo)
                    cargarDatosVehiculo(selectVehiculo, 'v_edit_');
                const selectConductor = document.querySelector('#ActualizarMantenimiento select[name="conductor"]');
                if (selectConductor)
                    cargarDatosConductor(selectConductor, 'c_edit_');
                const selectTecnico = document.querySelector('#ActualizarMantenimiento select[name="tecnico"]');
                if (selectTecnico)
                    cargarDatosTecnico(selectTecnico, 't_edit_');
            };

            // Indicador visual de scroll
            $(document).ready(function () {
                const tabla = $('.Tablas');
                if (tabla.length && tabla[0].scrollWidth > tabla[0].clientWidth) {
                    tabla.scroll(function () {
                        const scrollLeft = $(this).scrollLeft();
                        const scrollWidth = $(this)[0].scrollWidth;
                        const clientWidth = $(this)[0].clientWidth;

                        if (scrollLeft + clientWidth >= scrollWidth - 10) {
                            $(this).css('box-shadow', 'none');
                        } else {
                            $(this).css('box-shadow', 'inset -10px 0 15px -10px rgba(0,0,0,0.3)');
                        }
                    });
                    tabla.scroll();
                }
            });
        </script>
    </body>
</html>