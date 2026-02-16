package controlador;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import modelo.MantenimientoDTO;
import modelo.Tecnico;
import modelo.Vehiculo;
import modeloDao.MantenimientoDAO;
import modeloDao.TecnicoDAO;
import modeloDao.VehiculoDAO;
import modeloDao.HibernateUtil;

public class ReportesServlet extends HttpServlet {
    private MantenimientoDAO mantenimientoDAO = new MantenimientoDAO(HibernateUtil.getEntityManagerFactory());
    private VehiculoDAO vehiculoDAO = new VehiculoDAO(HibernateUtil.getEntityManagerFactory());
    private TecnicoDAO tecnicoDAO = new TecnicoDAO(HibernateUtil.getEntityManagerFactory());

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String format = req.getParameter("format");

        List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();
        List<Tecnico> tecnicos = tecnicoDAO.obtenerTodos();
        req.setAttribute("vehiculos", vehiculos);
        req.setAttribute("tecnicos", tecnicos);

        List<MantenimientoDTO> reportes = null;
        String titulo = "Reportes de Mantenimientos";

        if ("diario".equals(action)) {
            LocalDate fecha = LocalDate.parse(req.getParameter("fecha"));
            reportes = mantenimientoDAO.obtenerPorFecha(fecha);
            titulo = "Reporte Diario - " + fecha.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } else if ("porTecnico".equals(action)) {
            LocalDate fecha = LocalDate.parse(req.getParameter("fecha"));
            Integer idTecnico = Integer.parseInt(req.getParameter("tecnico"));
            reportes = mantenimientoDAO.obtenerPorTecnicoYFecha(idTecnico, fecha);
            Tecnico t = tecnicoDAO.obtenerPorId(idTecnico);
            titulo = "Mantenimientos del Técnico " + t.getRazonSocial() + " - " + fecha.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } else if ("porVehiculo".equals(action)) {
            Integer idVehiculo = Integer.parseInt(req.getParameter("vehiculo"));
            reportes = mantenimientoDAO.obtenerTodosDetallados().stream()
                    .filter(m -> m.getIdVehiculo().equals(idVehiculo))
                    .toList();
            Vehiculo v = vehiculoDAO.obtenerPorId(idVehiculo);
            titulo = "Historial de Mantenimientos - Vehículo " + v.getPlaca();
        }

        req.setAttribute("reportes", reportes);
        req.setAttribute("titulo", titulo);

        if ("pdf".equals(format)) {
            try {
                generarPDF(res, reportes, titulo);
                return;
            } catch (DocumentException e) {
                throw new ServletException("Error generando PDF", e);
            }
        }

        req.getRequestDispatcher("/Vistas/reportes.jsp").forward(req, res);
    }

    private void generarPDF(HttpServletResponse res, List<MantenimientoDTO> reportes, String titulo)
            throws DocumentException, IOException {
        res.setContentType("application/pdf");
        res.setHeader("Content-Disposition", "attachment; filename=\"reporte_mantenimientos.pdf\"");

        Document document = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
        PdfWriter.getInstance(document, res.getOutputStream());
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.DARK_GRAY);
        document.add(new Paragraph(titulo, titleFont));
        document.add(new Paragraph("Generado el " + LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")), FontFactory.getFont(FontFactory.HELVETICA, 10)));
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(17);
        table.setWidthPercentage(100);
        float[] widths = {3, 6, 10, 10, 10, 6, 6, 6, 4, 6, 8, 8, 6, 8, 10, 8, 10};
        table.setWidths(widths);

        addHeader(table, "Nº");
        addHeader(table, "Fecha");
        addHeader(table, "Problema");
        addHeader(table, "Diagnóstico");
        addHeader(table, "Trabajo");
        addHeader(table, "Placa");
        addHeader(table, "Marca");
        addHeader(table, "Modelo");
        addHeader(table, "Año");
        addHeader(table, "Cédula Cond.");
        addHeader(table, "Nombre Cond.");
        addHeader(table, "Apellido Cond.");
        addHeader(table, "Teléfono Cond.");
        addHeader(table, "RUC Técnico");
        addHeader(table, "Razón Social Téc.");
        addHeader(table, "Correo Técnico");
        addHeader(table, "Dirección Técnico");

        int i = 1;
        for (MantenimientoDTO m : reportes) {
            table.addCell(String.valueOf(i++));
            table.addCell(m.getFecha() != null ? m.getFecha().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "N/A");
            table.addCell(m.getProblema() != null ? m.getProblema() : "N/A");
            table.addCell(m.getDiagnostico() != null ? m.getDiagnostico() : "N/A");
            table.addCell(m.getTrabajoRecibido() != null ? m.getTrabajoRecibido() : "N/A");
            table.addCell(m.getPlaca() != null ? m.getPlaca() : "N/A");
            table.addCell(m.getMarca() != null ? m.getMarca() : "N/A");
            table.addCell(m.getModelo() != null ? m.getModelo() : "N/A");
            table.addCell(m.getAnio() != null ? m.getAnio().toString() : "N/A");
            table.addCell(m.getCedulaConductor() != null ? m.getCedulaConductor() : "N/A");
            table.addCell(m.getNombreConductor() != null ? m.getNombreConductor() : "N/A");
            table.addCell(m.getApellidoConductor() != null ? m.getApellidoConductor() : "N/A");
            table.addCell(m.getTelefonoConductor() != null ? m.getTelefonoConductor() : "N/A");
            table.addCell(m.getCedulaRucTecnico() != null ? m.getCedulaRucTecnico() : "N/A");
            table.addCell(m.getRazonSocialTecnico() != null ? m.getRazonSocialTecnico() : "N/A");
            table.addCell(m.getCorreoTecnico() != null ? m.getCorreoTecnico() : "N/A");
            table.addCell(m.getDireccionTecnico() != null ? m.getDireccionTecnico() : "N/A");
        }

        document.add(table);
        document.close();
    }

    private void addHeader(PdfPTable table, String header) {
        PdfPCell cell = new PdfPCell(new Phrase(header, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Font.BOLD, BaseColor.WHITE)));
        cell.setBackgroundColor(BaseColor.DARK_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5);
        table.addCell(cell);
    }
    @Override
protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
    doGet(req, res); // Maneja POST igual que GET (perfecto para reportes y email)
}
    
}