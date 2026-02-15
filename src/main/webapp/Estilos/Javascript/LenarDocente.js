/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

function obtenerYMostrarDatosDocente(pkDocente) {
    // Realizar una solicitud al servidor para obtener los datos del docente
    fetch('${pageContext.request.contextPath}/ObtenerDatosDocenteServlet?docenteId=' + pkDocente)
        .then(response => response.json())
        .then(docente => {
            // Llenar el formulario con los datos del docente
            document.getElementById('txtcodigo').value = docente.pkDocente;
            document.getElementById('txtnombres').value = docente.docNombres;
            document.getElementById('txtapellidos').value = docente.docApellidos;
            document.getElementById('txtDNI').value = docente.docCedula;
            document.getElementById('txtFhnacimiento').value = docente.docFechaNacimiento;
            document.getElementById('telFijo').value = docente.docTelefFijo;
            document.getElementById('telMovil').value = docente.docTelefMovil;
            document.getElementById('txrCorreo').value = docente.docCorreo;
            document.getElementById('txtNacionalidad').value = docente.docNacionalidad;
            document.getElementById('txtResidencia').value = docente.docDirecPermanente;
            document.getElementById('txtGenero').value = docente.docGenero;
            document.getElementById('txtEcivil').value = docente.docEstadoCivil;
            document.getElementById('txtTiposangre').value = docente.docTipoSangre;

            // Mostrar el modal después de llenar el formulario
            mostrarModal('ActualizarDocente');
        });
}

