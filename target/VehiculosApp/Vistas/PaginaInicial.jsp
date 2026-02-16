<%-- 
    Document   : PaginaInicial
    Created on : 31 may 2025, 16:17:43
    Author     : elijo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="${pageContext.request.contextPath}/Estilos/CSS/PagInicio.css" rel="stylesheet" type="text/css"/>

        <title>JSP Page</title>
    </head>
    <body>
        <img src="${pageContext.request.contextPath}/Estilos/IMAGE/Recursos-Humanos.jpeg" style="width: 100%; height: 1000px;" alt="Recursos Humanos"/>
        <style>
            body {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
                text-decoration: none;
                font-family: 'Roboto', sans-serif;
                background-color: rgb(26, 175, 175) !important;
                overflow: hidden; /* Evita que el contenido se desplace */

                background-image: url('ESTILOS/IMAGE/Recursos-Humanos.jpg');
                background-size: cover;         /* Cubre toda la pantalla */
                background-position: center;    /* Centra la imagen */
                background-repeat: no-repeat;   /* No repite la imagen */

                /* Alto completo */
            }


        </style>
    </body>
</html>
