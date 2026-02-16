<%--
  Document: reportes
  Author: Josué (Rey de Cayambe)
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelo.MantenimientoDTO" %>
<%@ page import="modelo.Vehiculo" %>
<%@ page import="modelo.Tecnico" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Reportes de Mantenimientos</title>

        <!-- Tus estilos originales (mantengo duplicados) -->
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/ESTILO/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
        <link href="${pageContext.request.contextPath}/Estilos/CSS/PERSONAL3.css" rel="stylesheet" type="text/css"/>
        <link href="${pageContext.request.contextPath}/Estilos/CSS/Modal.css" rel="stylesheet" type="text/css"/>
        <link href="../Estilos/CSS/BUSCADOR2.css" rel="stylesheet" type="text/css"/>

        <style>
            body {
                margin: 0;
                padding: 0 0 100px 0;
                font-family: Arial, sans-serif;
            }
            /* Contenedor con scroll horizontal y padding lateral */
            .Tablas {
                padding: 40px 30px 120px 30px;
                background: #f8f9fa;
                border-radius: 15px;
                box-shadow: 0 4px 20px rgba(0,0,0,0.1);
                overflow-x: auto;
                overflow-y: visible;
                width: 100%;
                scrollbar-width: thin;
                scrollbar-color: #34495e #ecf0f1;
            }
            .Tablas::-webkit-scrollbar {
                height: 14px;
            }
            .Tablas::-webkit-scrollbar-track {
                background: #ecf0f1;
                border-radius: 10px;
            }
            .Tablas::-webkit-scrollbar-thumb {
                background: #34495e;
                border-radius: 10px;
            }
            .Tablas::-webkit-scrollbar-thumb:hover {
                background: #2c3e50;
            }
            .button-container {
                display: flex;
                flex-wrap: wrap;
                gap: 10px;
                justify-content: center;
                margin-bottom: 30px;
            }
            .search {
                margin: 30px auto;
                text-align: center;
                background: #f8f9fa;
                padding: 20px;
                border-radius: 10px;
                box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                max-width: 95%;
            }
            .search label {
                font-weight: bold;
                margin-right: 10px;
                font-size: 1.1em;
            }
            .search select, .search input[type="date"] {
                margin-right: 10px;
                min-width: 250px;
                padding: 8px;
                border: 1px solid #ddd;
                border-radius: 5px;
            }
            .search button {
                min-width: 150px;
            }
            .report-title {
                text-align: center;
                margin: 40px 0;
                font-size: 2em;
                color: #2c3e50;
                font-weight: bold;
            }
            .no-data {
                text-align: center;
                padding: 50px;
                font-size: 1.3em;
                color: #7f8c8d;
            }
            /* Tabla con ancho mínimo para forzar scroll */
            table {
                width: 100%;
                min-width: 3000px; /* Ancho grande para scroll horizontal completo */
                border-collapse: separate;
                border-spacing: 0;
                background: white;
                border-radius: 10px;
                overflow: hidden;
                box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            }
            table thead th {
                background-color: #34495e;
                color: white;
                padding: 15px 12px;
                text-align: center;
                font-size: 1em;
                white-space: nowrap;
                position: sticky;
                top: 0;
                z-index: 10;
            }
            table tbody td {
                padding: 15px 12px;
                border-bottom: 1px solid #ddd;
                font-size: 0.95em;
                white-space: nowrap;
            }
            table tbody tr:hover {
                background-color: #f1f5f9;
            }
            /* Primera columna fija (Nº) – más ajustada */
            table th:first-child,
            table td:first-child {
                position: sticky;
                left: 0;
                background-color: #34495e;
                color: white;
                z-index: 5;
                min-width: 50px; /* Reducido para que sea estrecha */
                padding: 15px 8px; /* Padding más compacto */
                text-align: center;
            }
            table tbody td:first-child {
                background-color: #f8f9fa;
                color: #2c3e50;
                font-weight: bold;
                padding: 15px 8px;
            }
            /* Mensaje de scroll hint */
            .scroll-hint {
                text-align: center;
                color: #7f8c8d;
                font-size: 1em;
                margin-top: 15px;
                padding: 12px;
                background: #fff3cd;
                border-radius: 8px;
                border: 1px solid #ffc107;
            }
            /* Responsive */
            @media (max-width: 768px) {
                .search select, .search input[type="date"] {
                    min-width: 100%;
                    margin-bottom: 10px;
                }
                .search button {
                    width: 100%;
                }
                table {
                    font-size: 12px;
                }
                table thead th,
                table tbody td {
                    padding: 10px 5px;
                }
            }
        </style>
    </head>
    <body>
        <h1 class="text-center mb-5">Reportes de Mantenimientos</h1>

        <!-- Reporte Diario -->
        <div class="search">
            <form action="${pageContext.request.contextPath}/ReportesServlet" method="get">
                <input type="hidden" name="action" value="diario">
                <label><strong>📅 Reporte Diario</strong></label>
                <input type="date" name="fecha" required class="form-control d-inline-block w-auto">
                <button type="submit" class="search-button permission-button">
                    <i class="fas fa-calendar-day"></i> Generar Reporte Diario
                </button>
            </form>
        </div>

        <!-- Por Técnico en Fecha -->
        <div class="search">
            <form action="${pageContext.request.contextPath}/ReportesServlet" method="get">
                <input type="hidden" name="action" value="porTecnico">
                <label><strong>👷 Mantenimientos por Técnico</strong></label>
                <select name="tecnico" required class="form-control d-inline-block w-auto">
                    <option value="">-- Seleccione técnico --</option>
                    <% List<Tecnico> tecnicos = (List<Tecnico>) request.getAttribute("tecnicos");
                    if (tecnicos != null) {
                        for (Tecnico t : tecnicos) { %>
                    <option value="<%= t.getId() %>"><%= t.getRazonSocial() %></option>
                    <% } } %>
                </select>
                <input type="date" name="fecha" required class="form-control d-inline-block w-auto">
                <button type="submit" class="search-button permission-button">
                    <i class="fas fa-user-cog"></i> Generar por Técnico
                </button>
            </form>
        </div>

        <!-- Historial por Vehículo -->
        <div class="search">
            <form action="${pageContext.request.contextPath}/ReportesServlet" method="get">
                <input type="hidden" name="action" value="porVehiculo">
                <label><strong>🚗 Historial por Vehículo</strong></label>
                <select name="vehiculo" required class="form-control d-inline-block w-auto">
                    <option value="">-- Seleccione vehículo --</option>
                    <% List<Vehiculo> vehiculos = (List<Vehiculo>) request.getAttribute("vehiculos");
                    if (vehiculos != null) {
                        for (Vehiculo v : vehiculos) { %>
                    <option value="<%= v.getId() %>"><%= v.getPlaca() %> - <%= v.getMarca() %> <%= v.getModelo() %></option>
                    <% } } %>
                </select>
                <button type="submit" class="search-button permission-button">
                    <i class="fas fa-car"></i> Generar Historial
                </button>
            </form>
        </div>

        <br>

        <h2 class="report-title">
            <%= request.getAttribute("titulo") != null ? request.getAttribute("titulo") : "Seleccione un reporte para visualizar los resultados"%>
        </h2>

        <% if (request.getAttribute("reportes") != null && !((List<?>) request.getAttribute("reportes")).isEmpty()) { %>
            <!-- Botón Exportar a PDF (separado) -->
            <div class="button-container mb-4">
                <a href="${pageContext.request.contextPath}/ReportesServlet?<%= request.getQueryString() %>&format=pdf" class="permission-button btn-lg">
                    <i class="fas fa-file-pdf"></i> Exportar a PDF
                </a>
            </div>

            <!-- Botón Enviar por Email (separado, con formulario) -->
            <div class="search">
                <form action="${pageContext.request.contextPath}/ReportesServlet?<%= request.getQueryString() %>&format=email" method="post" class="d-inline-block">
                    <label><strong>Enviar Reporte por Email</strong></label>
                    <input type="email" name="sendEmail" placeholder="Correo destino (ej: gerente@elconstructor.com)" required class="form-control d-inline-block w-auto">
                    <button type="submit" class="permission-button btn-lg">
                        <i class="fas fa-envelope"></i> Enviar
                    </button>
                </form>
            </div>

            <!-- Mensaje de éxito -->
            <% if (request.getAttribute("mensajeExito") != null) { %>
            <div class="mensaje exito mt-3"><%= request.getAttribute("mensajeExito") %></div>
            <% } %>
        <% } %>

        <!-- Mensaje de ayuda para scroll -->
        <% if (request.getAttribute("reportes") != null && !((List<?>) request.getAttribute("reportes")).isEmpty()) { %>
        <div class="scroll-hint">
            <i class="fas fa-arrows-alt-h"></i>
            <strong>Desliza horizontalmente para ver más columnas →</strong>
        </div>
        <% } %>

        <!-- Tabla de resultados con scroll horizontal -->
        <div class="Tablas">
            <table>
                <thead>
                    <tr>
                        <th>Nº</th>
                        <th>Fecha</th>
                        <th>Problema</th>
                        <th>Diagnóstico</th>
                        <th>Trabajo Realizado</th>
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
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<MantenimientoDTO> reportes = (List<MantenimientoDTO>) request.getAttribute("reportes");
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        if (reportes != null && !reportes.isEmpty()) {
                            int i = 1;
                            for (MantenimientoDTO m : reportes) {
                    %>
                    <tr>
                        <td><%= i++ %></td>
                        <td><%= m.getFecha() != null ? m.getFecha().format(formatter) : "N/A" %></td>
                        <td><%= m.getProblema() != null ? m.getProblema() : "N/A" %></td>
                        <td><%= m.getDiagnostico() != null ? m.getDiagnostico() : "N/A" %></td>
                        <td><%= m.getTrabajoRecibido() != null ? m.getTrabajoRecibido() : "N/A" %></td>
                        <td><%= m.getPlaca() != null ? m.getPlaca() : "N/A" %></td>
                        <td><%= m.getMarca() != null ? m.getMarca() : "N/A" %></td>
                        <td><%= m.getModelo() != null ? m.getModelo() : "N/A" %></td>
                        <td><%= m.getAnio() != null ? m.getAnio() : "N/A" %></td>
                        <td><%= m.getCedulaConductor() != null ? m.getCedulaConductor() : "N/A" %></td>
                        <td><%= m.getNombreConductor() != null ? m.getNombreConductor() : "N/A" %></td>
                        <td><%= m.getApellidoConductor() != null ? m.getApellidoConductor() : "N/A" %></td>
                        <td><%= m.getTelefonoConductor() != null ? m.getTelefonoConductor() : "N/A" %></td>
                        <td><%= m.getCedulaRucTecnico() != null ? m.getCedulaRucTecnico() : "N/A" %></td>
                        <td><%= m.getRazonSocialTecnico() != null ? m.getRazonSocialTecnico() : "N/A" %></td>
                        <td><%= m.getCorreoTecnico() != null ? m.getCorreoTecnico() : "N/A" %></td>
                        <td><%= m.getDireccionTecnico() != null ? m.getDireccionTecnico() : "N/A" %></td>
                    </tr>
                    <%
                            }
                        } else if (request.getAttribute("titulo") != null && !request.getAttribute("titulo").equals("Reportes de Mantenimientos")) {
                    %>
                    <tr>
                        <td colspan="17" class="no-data">
                            <i class="fas fa-inbox" style="font-size: 48px; color: #ccc; display: block; margin-bottom: 20px;"></i>
                            <strong>No se encontraron mantenimientos para este reporte</strong>
                        </td>
                    </tr>
                    <%
                        } else {
                    %>
                    <tr>
                        <td colspan="17" class="no-data">
                            <i class="fas fa-search" style="font-size: 48px; color: #ccc; display: block; margin-bottom: 20px;"></i>
                            <strong>Seleccione un tipo de reporte arriba para visualizar los resultados</strong>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>

        <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
        <script src="${pageContext.request.contextPath}/ESTILOS/Javascript/Modal.js"></script>
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/CargarContenido.js"></script>
        <script>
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