/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

// Obtener el elemento donde se mostrará la hora actual
        const currentTimeElement = document.getElementById('current-time');

        // Función para obtener la hora actual en formato AM/PM
        function getCurrentTime() {
            const now = new Date();
            let hours = now.getHours();
            let minutes = now.getMinutes();
            const ampm = hours >= 12 ? 'PM' : 'AM';

            // Convertir las horas a formato de 12 horas
            hours = hours % 12;
            hours = hours ? hours : 12;

            // Agregar un cero inicial a los minutos si es necesario
            minutes = minutes < 10 ? '0' + minutes : minutes;

            // Construir la cadena de la hora actual
            const currentTime = hours + ':' + minutes + ' ' + ampm;

            // Actualizar el contenido del elemento con la hora actual
            currentTimeElement.textContent = currentTime;
        }

        // Llamar a la función para mostrar la hora actual al cargar la página
        getCurrentTime();

        // Actualizar la hora cada segundo
        setInterval(getCurrentTime, 1000);
