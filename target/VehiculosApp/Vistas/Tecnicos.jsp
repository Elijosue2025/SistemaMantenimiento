<%-- 
    Document   : Tecnicos
    Created on : 15 feb 2026, 08:10:16
    Author     : Josue
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Tecnico" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Técnicos</title>
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/ModalDocente.js" type="text/javascript"></script>

        <script src="${pageContext.request.contextPath}/Estilos/Javascript/Modal1.js" type="text/javascript"></script>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="${pageContext.request.contextPath}/Estilos/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/Estilos/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link href="../Estilos/CSS/BUSCADOR2.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    </head>

    <body>
        <h1>Registro de Técnicos</h1>

        <div class="button-container">
            <button class="add-button" onclick="mostrarModal('IngresarTecnico')">+ Agregar Técnico</button>

            <!-- Modal para Ingresar Técnico -->
            <div id="IngresarTecnico" class="modal">
                <form action="${pageContext.request.contextPath}/TecnicoServelet" method="POST" autocomplete="off">
                    <br>
                    <strong><h3>Ingreso de Técnicos</h3></strong>
                    <br>

                    <div class="form-group">
                        <label><strong>Cédula/RUC</strong></label>
                        <input type="text" class="form-control" name="cedulaRuc" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Razón Social</strong></label>
                        <input type="text" class="form-control" name="razonSocial" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Correo Electrónico</strong></label>
                        <input type="email" class="form-control" name="correo" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Dirección</strong></label>
                        <input type="text" class="form-control" name="direccion" required>
                    </div>
                    <br>

                    <div class="SaveCanbutton">
                        <button type="button" onclick="cerrarModal('IngresarTecnico')" class="actualizar-button">Cancelar</button>
                        <button type="submit" class="permission-button" name="accion" value="guardar">Guardar</button>
                    </div>
                </form>
            </div>

            <div class="overlay" id="overlay"></div>

            <div class="search">
                <form action="${pageContext.request.contextPath}/TecnicoServelet?accion=filtrar" method="get" autocomplete="off">
                    <select class="options-button" name="criterio">
                        <option value="cedulaRuc">Cédula/RUC</option>
                        <option value="razonSocial">Razón Social</option>
                        <option value="correo">Correo</option>
                        <option value="direccion">Dirección</option>
                        <option value="estado">Estado</option>
                        <option value="id">ID</option>
                    </select>
                    <input type="text" name="busqueda" placeholder="Buscar...">
                    <button type="submit" name="accion" value="filtrar" class="search-button">Buscar</button>
                </form>
            </div>
        </div>

        <br><br><br>

        <div class="Tablas">
            <table>
                <thead>
                    <tr>
                        <th scope="col">Nº</th>
                        <th scope="col">Cédula/RUC</th>
                        <th scope="col">Razón Social</th>
                        <th scope="col">Correo</th>
                        <th scope="col">Dirección</th>
                        <th class="pintar-header"><span>Estado</span></th>
                        <th class="pintar-header"><span>Acciones</span></th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Tecnico> listaTecnicos = (List<Tecnico>) request.getAttribute("listaTecnicos");
                        if (listaTecnicos != null && !listaTecnicos.isEmpty()) {
                            int i = 1;
                            for (Tecnico tecnico : listaTecnicos) {
                    %>
                    <tr>
                        <td class="numero"><%= i++ %></td>
                        <td class="CedulaRuc"><%= tecnico.getCedulaRuc() %></td>
                        <td class="RazonSocial"><%= tecnico.getRazonSocial() %></td>
                        <td class="Correo"><%= tecnico.getCorreo() %></td>
                        <td class="Direccion"><%= tecnico.getDireccion() %></td>
                        <td class="Estado">
                            <span class="<%= tecnico.getActivo() ? "estado-activo" : "estado-inactivo" %>">
                                <%= tecnico.getActivo() ? "Activo" : "Inactivo" %>
                            </span>
                        </td>
                        <td class="text-center">
                            <div class="button-container">
                                <a class="permission-button" href="TecnicoServelet?accion=obtenerPorId&tipo=editar&pkTecnico=<%= tecnico.getId() %>">
                                    Actualizar
                                </a>
                                <a class="cancel-button" href="TecnicoServelet?accion=obtenerPorId&tipo=eliminar&pkTecnico=<%= tecnico.getId() %>">
                                    Eliminar
                                </a>
                            </div>
                        </td>

                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="7">
                            <strong>No hay ningún registro actualmente</strong><br>
                            <a id="myButton" class="btn" href="${pageContext.request.contextPath}/TecnicoServelet?accion=listar">
                                <strong>Ver todos los técnicos</strong>
                            </a>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>

            </table>

            <%
                Tecnico tecnico = (Tecnico) request.getAttribute("tecnico");
                if (tecnico != null) {
                    String tipo = request.getAttribute("tipo").toString();
                    if (tipo.equals("eliminar")) {
            %>
            <!-- Modal para Eliminar Técnico -->
            <div id="EliminarTecnico" class="modal" style="display:block">
                <form action="${pageContext.request.contextPath}/TecnicoServelet" method="POST" autocomplete="off">
                    <br>
                    <h2>¿Estás seguro que desea eliminar este registro?<br>Se eliminarán los siguientes datos:</h2>
                    <strong><h3>Datos del Técnico</h3></strong>

                    <!-- ID como campo oculto -->
                    <input type="hidden" name="id" value="<%= tecnico.getId() %>">

                    <div class="form-group">
                        <label><strong>ID</strong></label>
                        <input type="text" class="form-control" value="<%= tecnico.getId() %>" readonly>
                    </div><br>

                    <div class="form-group">
                        <label><strong>Cédula/RUC</strong></label>
                        <input type="text" class="form-control" value="<%= tecnico.getCedulaRuc() %>" readonly>
                    </div><br>

                    <div class="form-group">
                        <label><strong>Razón Social</strong></label>
                        <input type="text" class="form-control" value="<%= tecnico.getRazonSocial() %>" readonly>
                    </div><br>

                    <div class="form-group">
                        <label><strong>Correo</strong></label>
                        <input type="email" class="form-control" value="<%= tecnico.getCorreo() %>" readonly>
                    </div><br>

                    <div class="form-group">
                        <label><strong>Dirección</strong></label>
                        <input type="text" class="form-control" value="<%= tecnico.getDireccion() %>" readonly>
                    </div><br>

                    <div class="form-group">
                        <label><strong>Estado</strong></label>
                        <input type="text" class="form-control" value="<%= tecnico.getActivo() ? "Activo" : "Inactivo" %>" readonly>
                    </div><br>

                    <div class="SaveCanbutton">
                        <button type="button" onclick="cerrarModal('EliminarTecnico')" class="actualizar-button">Cancelar</button>
                        <button type="submit" class="permission-button" name="accion" value="eliminar">Eliminar</button>
                    </div>
                </form>
            </div>
            <% } else { %>
            <!-- Modal para Actualizar Técnico -->
            <div id="ActualizarTecnico" class="modal" style="display:block">
                <form action="${pageContext.request.contextPath}/TecnicoServelet" method="POST" autocomplete="off">
                    <br>
                    <strong><h3>Actualizar Técnico</h3></strong>

                    <div class="form-group">
                        <label><strong>ID</strong></label>
                        <input type="text" name="id" value="<%= tecnico.getId() %>" readonly>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Cédula/RUC</strong></label>
                        <input type="text" class="form-control" name="cedulaRuc" value="<%= tecnico.getCedulaRuc() %>" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Razón Social</strong></label>
                        <input type="text" class="form-control" name="razonSocial" value="<%= tecnico.getRazonSocial() %>" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Correo Electrónico</strong></label>
                        <input type="email" class="form-control" name="correo" value="<%= tecnico.getCorreo() %>" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Dirección</strong></label>
                        <input type="text" class="form-control" name="direccion" value="<%= tecnico.getDireccion() %>" required>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Estado</strong></label>
                        <select class="form-control" name="activo" required>
                            <option value="true" <%= tecnico.getActivo() ? "selected" : "" %>>Activo</option>
                            <option value="false" <%= !tecnico.getActivo() ? "selected" : "" %>>Inactivo</option>
                        </select>
                    </div>
                    <br>

                    <div class="SaveCanbutton">
                        <button type="button" onclick="cerrarModal('ActualizarTecnico')" class="actualizar-button">Cancelar</button>
                        <button type="submit" class="permission-button" name="accion" value="actualizar">Guardar</button>
                    </div>
                </form>
            </div>
            <% } } %>

            <!-- Mensaje de respuesta -->
            <% 
                String mensajeExito = (String) request.getSession().getAttribute("mensajeExito");
                String mensajeError = (String) request.getSession().getAttribute("mensajeError");
                
                if (mensajeExito != null) {
                    request.getSession().removeAttribute("mensajeExito");
            %>
            <div class="modal mensaje-container">
                <div class="mensaje"><%= mensajeExito %></div>
            </div>
            <% } %>
            
            <% if (mensajeError != null) {
                    request.getSession().removeAttribute("mensajeError");
            %>
            <div class="modal mensaje-container">
                <div class="mensaje"><%= mensajeError %></div>
            </div>
            <% } %>

            <script src="https://code.jquery.com/jquery-3.7.1.min.js" integrity="sha256-/JqT3SQfawRcv/BIHPThkBvs0OEvtFFmqPF/lYI/Cxo=" crossorigin="anonymous"></script>
            <script src="${pageContext.request.contextPath}/ESTILOS/Javascript/Modal.js" type="text/javascript"></script>
            <script src="${pageContext.request.contextPath}/Estilos/Javascript/CargarContenido.js" type="text/javascript"></script>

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
            </style>


    </body>


</html>