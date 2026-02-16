<%--
  Document: index (Dashboard principal para Gestión de Vehículos y Mantenimientos)
  Author: Josué (Rey de Cayambe)
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
        <title>Gestión de Vehículos y Mantenimientos</title>

        <!-- Font Awesome -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

        <!-- Google Fonts -->
        <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600&display=swap" rel="stylesheet">

        <!-- Tus CSS -->
        <link href="${pageContext.request.contextPath}/css/app.css" rel="stylesheet">
        <link href="${pageContext.request.contextPath}/Estilos/CSS/app.css" rel="stylesheet">
        <link href="${pageContext.request.contextPath}/Estilos/CSS/Nav.css" rel="stylesheet">

        <!-- Scripts -->
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/HORARIO.js"></script>
        <script src="${pageContext.request.contextPath}/Estilos/Javascript/Iframe_PRIN.js"></script>
    </head>
    <body>
        <div class="wrapper">
            <!-- Sidebar -->
            <nav id="sidebar" class="sidebar js-sidebar">
                <div class="sidebar-content js-simplebar">
                    <a class="sidebar-brand" href="index.jsp">
                        <span class="align-middle">AppVehiculos</span>
                    </a>

                    <ul class="sidebar-nav">
                        <li class="sidebar-header">Menú Principal</li>

                        <li class="sidebar-item active">
                            <a class="sidebar-link" href="${pageContext.request.contextPath}/Vistas/PaginaInicial.jsp" target="iframeContent">
                                <i class="fas fa-tachometer-alt"></i> <span class="align-middle">Dashboard</span>
                            </a>
                        </li>

                        <li class="sidebar-item">
                            <a class="sidebar-link" href="${pageContext.request.contextPath}/ConductorServlet?accion=listar" target="iframeContent">
                                <i class="fas fa-users"></i> <span class="align-middle">Conductores</span>
                            </a>
                        </li>

                        <li class="sidebar-item">
                            <a class="sidebar-link" href="${pageContext.request.contextPath}/VehiculoServelet?accion=listar" target="iframeContent">
                                <i class="fas fa-car"></i> <span class="align-middle">Vehículos</span>
                            </a>
                        </li>

                        <li class="sidebar-item">
                            <a class="sidebar-link" href="${pageContext.request.contextPath}/TecnicoServelet?accion=listar" target="iframeContent">
                                <i class="fas fa-tools"></i> <span class="align-middle">Técnicos</span>
                            </a>
                        </li>

                        <li class="sidebar-item">
                            <a class="sidebar-link" href="${pageContext.request.contextPath}/MantenimientoServlet?action=listar" target="iframeContent">
                                <i class="fas fa-wrench"></i> <span class="align-middle">Mantenimientos</span>
                            </a>
                        </li>
                        <li class="sidebar-item">
                            <a class="sidebar-link" href="${pageContext.request.contextPath}/ReportesServlet" target="iframeContent">
                                <i class="fas fa-chart-bar"></i> <span class="align-middle">Reportes</span>
                            </a>
                        </li>
                    </ul>
                </div>
            </nav>

            <!-- Main content -->
            <div class="main d-flex flex-column vh-100">
                <!-- Navbar superior -->
                <nav class="navbar navbar-expand navbar-light navbar-bg px-4">
                    <a class="sidebar-toggle js-sidebar-toggle mr-3">
                        <i class="fas fa-bars hamburger align-self-center"></i>
                    </a>

                    <ul class="navbar-nav d-flex flex-row align-items-center ms-auto">
                        <li class="nav-item">
                            <a class="nav-link" href="#">
                                <i class="fa fa-user"></i> Josué
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="#" onclick="alert('Cambiar clave (función pendiente)')">
                                <i class="fa fa-key"></i> Clave
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/login.jsp">
                                <i class="fa fa-sign-out"></i> Salir
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="#">
                                <i class="fa fa-clock"></i> <span id="current-time"></span>
                            </a>
                        </li>
                    </ul>
                </nav>

                <!-- Contenido principal (iframe) -->
                <div class="content flex-grow-1 p-0">
                    <iframe id="iframeContent" name="iframeContent" 
                            style="width: 100%; height: 100vh; border: none;" 
                            src="${pageContext.request.contextPath}/Vistas/PaginaInicial.jsp">
                    </iframe>
                </div>
            </div>
        </div>

        <!-- Scripts al final -->
        <script>
            // Carga inicial del dashboard
            function cargarContenidoInicial(pagina) {
                document.getElementById("iframeContent").src = "${pageContext.request.contextPath}/" + pagina;
            }
            cargarContenidoInicial("Vistas/PaginaInicial.jsp");
        </script>
    </body>
</html>