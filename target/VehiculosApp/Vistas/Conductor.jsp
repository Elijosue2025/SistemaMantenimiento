<%--
Document : Conductores
Created on : 14 feb. 2026
Author : Josue
--%>
<%--
  Document: conductores
  Author: Josué 
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Conductor" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Conductores</title>

        <!-- Tus estilos originales (mantengo duplicados como en el de clientes) -->
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
        <link href="${pageContext.request.contextPath}/Estilos/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/Estilos/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link href="../Estilos/CSS/BUSCADOR2.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

        <!-- Tus scripts -->
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/ModalDocente.js" type="text/javascript"></script>
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/Modal1.js" type="text/javascript"></script>
        <script src="${pageContext.request.contextPath}/ESTILOS/Javascript/Modal.js" type="text/javascript"></script>
        <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

        <style>
            .Tablas {
                padding-bottom: 80px; /* espacio extra para no tapar el último registro */
            }
            .table td, .table th {
                padding: 12px 10px; /* espaciado interno de celdas */
            }
            .button-container {
                display: flex;
                flex-wrap: wrap;
                gap: 5px;
                justify-content: center;
            }
            .mensaje {
                padding: 15px;
                margin: 10px 0;
                border-radius: 5px;
                text-align: center;
            }
            .mensaje.exito {
                background-color: #d4edda;
                color: #155724;
                border: 1px solid #c3e6cb;
            }
            .mensaje.error {
                background-color: #f8d7da;
                color: #721c24;
                border: 1px solid #f5c6cb;
            }
        </style>
    </head>
    <body>
        <h1>Registro de Conductores</h1>

        <div class="button-container">
            <button class="add-button" onclick="mostrarModal('IngresarConductor')">
                + Agregar Conductor
            </button>
        </div>

        <!-- Buscador -->
        <div class="search">
            <form action="${pageContext.request.contextPath}/ConductorServlet?accion=filtrar" method="get" autocomplete="off">
                <select class="options-button" name="criterio">
                    <option value="cedula">Cédula</option>
                    <option value="nombre">Nombres</option>
                    <option value="apellido">Apellidos</option>
                    <option value="telefono">Teléfono</option>
                    <option value="id">ID</option>
                </select>
                <input type="text" name="busqueda" placeholder="Buscar conductores...">
                <button type="submit" class="search-button">Buscar</button>
            </form>
        </div>

        <br><br><br>

        <!-- Tabla -->
        <div class="Tablas">
            <table>
                <thead>
                    <tr>
                        <th>Nº</th>
                        <th>Cédula</th>
                        <th>Nombres</th>
                        <th>Apellidos</th>
                        <th>Teléfono</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Conductor> listaConductores = (List<Conductor>) request.getAttribute("listaConductores");
                        if (listaConductores != null && !listaConductores.isEmpty()) {
                            int i = 1;
                            for (Conductor c : listaConductores) {
                    %>
                    <tr>
                        <td class="numero"><%= i++%></td>
                        <td><%= c.getCedula() != null ? c.getCedula() : "N/A"%></td>
                        <td><%= c.getNombre() != null ? c.getNombre() : "N/A"%></td>
                        <td><%= c.getApellido() != null ? c.getApellido() : "N/A"%></td>
                        <td><%= c.getTelefono() != null ? c.getTelefono() : "N/A"%></td>
                        <td class="text-center">
                            <div class="button-container">
                                <a class="permission-button" href="${pageContext.request.contextPath}/ConductorServlet?accion=obtenerPorId&tipo=editar&pkConductor=<%= c.getId()%>">
                                    Actualizar
                                </a>
                                <a class="cancel-button" href="${pageContext.request.contextPath}/ConductorServlet?accion=obtenerPorId&tipo=eliminar&pkConductor=<%= c.getId()%>">
                                    Eliminar
                                </a>
                            </div>
                        </td>
                    </tr>
                    <%
                        }
                    } else {
                    %>
                    <tr>
                        <td colspan="6">
                            <strong>No hay ningún conductor registrado actualmente</strong><br>
                            <a class="btn" href="${pageContext.request.contextPath}/ConductorServlet?accion=listar">
                                <strong>Ver todos los conduct Mantenimientos</strong>
                            </a>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>

        <!-- Modal para Ingresar Conductor -->
        <div id="IngresarConductor" class="modal">
            <form action="${pageContext.request.contextPath}/ConductorServlet" method="POST" autocomplete="off">
                <br>
                <strong><h3>Ingreso de Conductor</h3></strong>
                <br>
                <div class="form-group">
                    <label><strong>Cédula</strong></label>
                    <input type="text"
                           class="form-control"
                           name="cedula"
                           maxlength="10"
                           pattern="\d{10}"
                           title="La cédula debe tener exactamente 10 dígitos numéricos"
                           required
                           oninput="this.value = this.value.replace(/[^0-9]/g, '')"
                           placeholder="Ej: 0102030405">
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Nombres</strong></label>
                    <input type="text" class="form-control" name="nombre" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Apellidos</strong></label>
                    <input type="text" class="form-control" name="apellido" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Teléfono</strong></label>
                    <input type="text" class="form-control" name="telefono" required>
                </div>
                <br>
                <div class="SaveCanbutton">
                    <button type="button" onclick="cerrarModal('IngresarConductor')" class="actualizar-button">Cancelar</button>
                    <button type="submit" class="permission-button" name="accion" value="guardar">Guardar</button>
                </div>
            </form>
        </div>

        <!-- Modal para Actualizar Conductor -->
        <%
            Conductor conductor = (Conductor) request.getAttribute("conductor");
            if (conductor != null && "editar".equals(request.getAttribute("tipo"))) {
        %>
        <div id="ActualizarConductor" class="modal" style="display:block">
            <form action="${pageContext.request.contextPath}/ConductorServlet" method="POST" autocomplete="off">
                <br>
                <strong><h3>Actualizar Conductor</h3></strong>
                <div class="form-group">
                    <label><strong>ID</strong></label>
                    <input type="text" name="id" value="<%= conductor.getId()%>" readonly>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Cédula</strong></label>
                    <input type="text" class="form-control" name="cedula" value="<%= conductor.getCedula() != null ? conductor.getCedula() : ""%>" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Nombres</strong></label>
                    <input type="text" class="form-control" name="nombre" value="<%= conductor.getNombre() != null ? conductor.getNombre() : ""%>" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Apellidos</strong></label>
                    <input type="text" class="form-control" name="apellido" value="<%= conductor.getApellido() != null ? conductor.getApellido() : ""%>" required>
                </div>
                <br>
                <div class="form-group">
                    <label><strong>Teléfono</strong></label>
                    <input type="text" class="form-control" name="telefono" value="<%= conductor.getTelefono() != null ? conductor.getTelefono() : ""%>" required>
                </div>
                <br>
                <div class="SaveCanbutton">
                    <button type="button" onclick="cerrarModal('ActualizarConductor')" class="actualizar-button">Cancelar</button>
                    <button type="submit" class="permission-button" name="accion" value="actualizar">Guardar</button>
                </div>
            </form>
        </div>
        <%
            }
        %>

        <!-- Modal para Eliminar Conductor -->
        <%
            if (conductor != null && "eliminar".equals(request.getAttribute("tipo"))) {
        %>
        <div id="EliminarConductor" class="modal" style="display:block">
            <form action="${pageContext.request.contextPath}/ConductorServlet" method="GET" autocomplete="off">
                <br>
                <h2>¿Estás seguro que desea eliminar este registro?</h2>
                <p><strong>Nota:</strong> Los conductores no pueden ser eliminados según las reglas del sistema.</p>
                <strong><h3>Datos del Conductor</h3></strong>
                <input type="hidden" name="id" value="<%= conductor.getId()%>">
                <div class="form-group">
                    <label><strong>Cédula</strong></label>
                    <input type="text" class="form-control" value="<%= conductor.getCedula()%>" readonly>
                </div><br>
                <div class="form-group">
                    <label><strong>Nombres</strong></label>
                    <input type="text" class="form-control" value="<%= conductor.getNombre()%>" readonly>
                </div><br>
                <div class="form-group">
                    <label><strong>Apellidos</strong></label>
                    <input type="text" class="form-control" value="<%= conductor.getApellido()%>" readonly>
                </div><br>
                <div class="form-group">
                    <label><strong>Teléfono</strong></label>
                    <input type="text" class="form-control" value="<%= conductor.getTelefono()%>" readonly>
                </div><br>
                <div class="SaveCanbutton">
                    <button type="button" onclick="cerrarModal('EliminarConductor')" class="actualizar-button">Cancelar</button>
                    <button type="button" class="permission-button" disabled>Eliminar</button>
                </div>
            </form>
        </div>
        <%
            }
        %>

        <!-- Mensaje de respuesta -->
        <% if (request.getAttribute("mensaje") != null) {%>
        <div class="mensaje error"><%= request.getAttribute("mensaje")%></div>
        <% }%>

        <!-- Overlay -->
        <div class="overlay" id="overlay"></div>
    </body>
</html>