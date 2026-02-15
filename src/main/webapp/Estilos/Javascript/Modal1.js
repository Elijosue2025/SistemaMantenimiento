/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


// Función para mostrar el modal
        function mostrarModal(idModal) {
            var modal = document.getElementById(idModal);
            modal.style.display = 'block';
        }

        // Función para cerrar el modal
        function cerrarModal(idModal) {
            var modal = document.getElementById(idModal);
            modal.style.display = 'none';
        }

        // Cierra el modal si el usuario hace clic fuera del contenido
        window.onclick = function (event) {
            var modal = document.getElementById('modalPermisoExtra');
            if (event.target === modal) {
                modal.style.display = 'none';
            }
        };