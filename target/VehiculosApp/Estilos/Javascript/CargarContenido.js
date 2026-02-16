/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

 function cargarContenido(pagina) {
                var contexto = "${pageContext.request.contextPath}";
                document.getElementById("iframeContent").src = contexto + "/" + pagina;
            }
