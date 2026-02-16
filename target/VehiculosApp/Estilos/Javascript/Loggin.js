/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


document.addEventListener('DOMContentLoaded', function () {
    var parametros = new URLSearchParams(window.location.search);
    var modalError = document.getElementById('modal-form');
    var modalBloqueo = document.getElementById('modal');
    var tiempoRestanteElement = document.getElementById('tiempoRestante');
    var intentosRestantesModalElement = document.getElementById('intentosRestantesModal');
    var intentosRestantesElement = document.getElementById('intentosRestantes');
    var bloqueo = parametros.get('bloqueo') === 'true';
    var error = parametros.get('error') === 'true';
    var intentos = parametros.get('intentos');
    var tiempo = parametros.get('tiempo') || 5;

    intentosRestantesModalElement.textContent = intentos;
    intentosRestantesElement.textContent = intentos;

    if (bloqueo) {
        tiempoRestanteElement.textContent = tiempo + ':00';

        var minutos = tiempo - 1;
        var segundos = 59;
        var timer = setInterval(function () {
            if (segundos === 0) {
                minutos--;
                segundos = 59;
            } else {
                segundos--;
            }

            if (minutos === 0 && segundos === 0) {
                clearInterval(timer);
                modalBloqueo.style.display = 'none';
            }

            tiempoRestanteElement.textContent = minutos + ':' + (segundos < 10 ? '0' + segundos : segundos);
        }, 1000);

        modalBloqueo.style.display = 'block';
    } else {
        modalBloqueo.style.display = 'none';

        if (error && intentos > 0) {
            modalError.style.display = 'block';

            window.addEventListener('click', function (event) {
                if (event.target === modalError) {
                    modalError.style.display = 'none';
                }
            });

            window.addEventListener('keydown', function (event) {
                if (event.key === 'Enter') {
                    modalError.style.display = 'none';
                }
            });
        } else {
            modalError.style.display = 'none';
        }
    }
});