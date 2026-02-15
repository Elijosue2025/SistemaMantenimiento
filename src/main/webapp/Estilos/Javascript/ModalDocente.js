// Función para mostrar el modal
function mostrarModal(idModal, fila) {
    var modal = document.getElementById(idModal);
    modal.style.display = 'block';

    // Cierra el modal si el usuario hace clic fuera del contenido
    window.onclick = function (event) {
        if (event.target === modal) {
            cerrarModal(idModal);
        }
    };

    // Agrega eventos de clic a los botones dentro del modal
    var cancelButton = modal.querySelector('.cancel-button');
    var saveButton = modal.querySelector('.save-button');
    var closeButton = modal.querySelector('.close');

    cancelButton.addEventListener('click', function () {
        cerrarModal(idModal);
    });

    saveButton.addEventListener('click', function () {
        console.log('Datos guardados');
        cerrarModal(idModal);
    });

    closeButton.addEventListener('click', function () {
        cerrarModal(idModal);
    });

    // Llenar el formulario al mostrar el modal
    FormularioDoEditar(fila);
}

// Función para cerrar el modal
function cerrarModal(idModal) {
    var modal = document.getElementById(idModal);
    modal.style.display = 'none';
}

// Resto de tu código...
