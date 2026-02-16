<%-- 
    Document   : Vehiculos
    Created on : 15 feb 2026, 10:00:00
    Author     : Josue
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Vehiculo" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Vehículos</title>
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
        <h1>Registro de Vehículos</h1>

        <div class="button-container">
            <button class="add-button" onclick="mostrarModal('IngresarVehiculo')">+ Agregar Vehículo</button>

            <!-- Modal para Ingresar Vehículo -->
            <div id="IngresarVehiculo" class="modal">
                <form action="${pageContext.request.contextPath}/VehiculoServelet" method="POST" autocomplete="off">
                    <br>
                    <strong><h3>Ingreso de Vehículos</h3></strong>
                    <br>

                    <div class="form-group">
                        <label><strong>Placa</strong></label>
                        <input type="text" class="form-control" name="placa" required maxlength="10" style="text-transform: uppercase;">
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Marca</strong></label>
                        <input type="text" class="form-control" name="marca" required maxlength="50">
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Modelo</strong></label>
                        <input type="text" class="form-control" name="modelo" required maxlength="50">
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Año</strong></label>
                        <input type="number" class="form-control" name="anio" required min="1900" max="2100">
                    </div>
                    <br>

                    <div class="SaveCanbutton">
                        <button type="button" onclick="cerrarModal('IngresarVehiculo')" class="actualizar-button">Cancelar</button>
                        <button type="submit" class="permission-button" name="accion" value="guardar">Guardar</button>
                    </div>
                </form>
            </div>

            <div class="overlay" id="overlay"></div>

            <div class="search">
                <form action="${pageContext.request.contextPath}/VehiculoServelet?accion=filtrar" method="get" autocomplete="off">
                    <select class="options-button" name="criterio">
                        <option value="placa">Placa</option>
                        <option value="marca">Marca</option>
                        <option value="modelo">Modelo</option>
                        <option value="anio">Año</option>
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
                        <th scope="col">Placa</th>
                        <th scope="col">Marca</th>
                        <th scope="col">Modelo</th>
                        <th scope="col">Año</th>
                        <th class="pintar-header"><span>Acciones</span></th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Vehiculo> listaVehiculos = (List<Vehiculo>) request.getAttribute("listaVehiculos");
                        if (listaVehiculos != null && !listaVehiculos.isEmpty()) {
                            int i = 1;
                            for (Vehiculo vehiculo : listaVehiculos) {
                    %>
                    <tr>
                        <td class="numero"><%= i++ %></td>
                        <td class="Placa"><%= vehiculo.getPlaca() %></td>
                        <td class="Marca"><%= vehiculo.getMarca() %></td>
                        <td class="Modelo"><%= vehiculo.getModelo() %></td>
                        <td class="Anio"><%= vehiculo.getAnio() %></td>
                        <td class="text-center">
                            <div class="button-container">
                                <a class="permission-button" href="VehiculoServelet?accion=obtenerPorId&tipo=editar&pkVehiculo=<%= vehiculo.getId() %>">
                                    Actualizar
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
                            <strong>No hay ningún registro actualmente</strong><br>
                            <a id="myButton" class="btn" href="${pageContext.request.contextPath}/VehiculoServelet?accion=listar">
                                <strong>Ver todos los vehículos</strong>
                            </a>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>

            </table>

            <%
                Vehiculo vehiculo = (Vehiculo) request.getAttribute("vehiculo");
                if (vehiculo != null) {
                    String tipo = request.getAttribute("tipo").toString();
                    if (tipo.equals("editar")) {
            %>
            <!-- Modal para Actualizar Vehículo -->
            <div id="ActualizarVehiculo" class="modal" style="display:block">
                <form action="${pageContext.request.contextPath}/VehiculoServelet" method="POST" autocomplete="off">
                    <br>
                    <strong><h3>Actualizar Vehículo</h3></strong>

                    <div class="form-group">
                        <label><strong>ID</strong></label>
                        <input type="text" name="id" value="<%= vehiculo.getId() %>" readonly>
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Placa</strong></label>
                        <input type="text" class="form-control" name="placa" value="<%= vehiculo.getPlaca() %>" required maxlength="10" style="text-transform: uppercase;">
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Marca</strong></label>
                        <input type="text" class="form-control" name="marca" value="<%= vehiculo.getMarca() %>" required maxlength="50">
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Modelo</strong></label>
                        <input type="text" class="form-control" name="modelo" value="<%= vehiculo.getModelo() %>" required maxlength="50">
                    </div>
                    <br>

                    <div class="form-group">
                        <label><strong>Año</strong></label>
                        <input type="number" class="form-control" name="anio" value="<%= vehiculo.getAnio() %>" required min="1900" max="2100">
                    </div>
                    <br>

                    <div class="SaveCanbutton">
                        <button type="button" onclick="cerrarModal('ActualizarVehiculo')" class="actualizar-button">Cancelar</button>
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