package controlador;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.util.ArrayList;
import modelo.AdminModelo; // Asegúrate de que este import coincida con tu modelo

public class ReportePDF {

    public void generarReporteResultados(String tituloProceso) {
        AdminModelo modelo = new AdminModelo();

        // --- VALIDACIÓN RF-19: OBTENER FECHA PARA VER SI YA CERRÓ ---
        java.util.Date fechaCierre = modelo.obtenerFechaCierre(tituloProceso);
        java.util.Date ahora = new java.util.Date();
        
        // Si la fechaCierre existe y la hora actual es ANTES del cierre, bloqueamos.
        if (fechaCierre != null && ahora.before(fechaCierre)) {
            javax.swing.JOptionPane.showMessageDialog(null, 
                "RESTRICCIÓN (RF-19): Los resultados no son públicos todavía.\n" +
                "La elección cierra el: " + fechaCierre);
            return;
        }
        
        // --- 1. OBTENER DATOS (RF-17) ---
        ArrayList<AdminModelo.ResultadoVotacion> resultados = modelo.obtenerConteoVotos(tituloProceso);
        int votosNulos = modelo.obtenerVotosNulos(tituloProceso);

        // --- 2. CÁLCULOS MATEMÁTICOS ---
        int totalVotosValidos = 0;
        for (AdminModelo.ResultadoVotacion r : resultados) {
            totalVotosValidos += r.votos;
        }
        int granTotal = totalVotosValidos + votosNulos;

        if (granTotal == 0) {
            javax.swing.JOptionPane.showMessageDialog(null, "No hay votos registrados para generar reporte.");
            return;
        }

        // Determinar Ganador y Porcentajes (RF-18)
        AdminModelo.ResultadoVotacion ganador = null;
        int maxVotos = -1;
        boolean esEmpate = false;

        for (AdminModelo.ResultadoVotacion r : resultados) {
            r.porcentaje = ((double) r.votos / granTotal) * 100;

            if (r.votos > maxVotos) {
                maxVotos = r.votos;
                ganador = r;
                esEmpate = false;
            } else if (r.votos == maxVotos) {
                esEmpate = true;
            }
        }
        double porcentajeNulos = ((double) votosNulos / granTotal) * 100;

        // --- 3. GENERAR PDF ---
        Document documento = new Document();
        try {
            // Guardar en el Escritorio del usuario
            String ruta = System.getProperty("user.home") + "/Desktop/Resultados_" + tituloProceso + ".pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(ruta));
            documento.open();

            // TÍTULO
            Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.DARK_GRAY);
            Paragraph titulo = new Paragraph("ACTA OFICIAL DE RESULTADOS", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);
            
            documento.add(new Paragraph("\nProceso: " + tituloProceso));
            documento.add(new Paragraph("Generado el: " + new java.util.Date()));
            documento.add(new Paragraph("Total Votos: " + granTotal));
            documento.add(new Paragraph("----------------------------------------------------------\n\n"));

            // TABLA
            PdfPTable tabla = new PdfPTable(3);
            tabla.setWidthPercentage(100);
            
            tabla.addCell("Lista / Opción");
            tabla.addCell("Votos");
            tabla.addCell("Porcentaje");

            for (AdminModelo.ResultadoVotacion r : resultados) {
                tabla.addCell(r.nombreLista);
                tabla.addCell(String.valueOf(r.votos));
                tabla.addCell(String.format("%.2f %%", r.porcentaje));
            }

            // Nulos
            tabla.addCell("NULOS");
            tabla.addCell(String.valueOf(votosNulos));
            tabla.addCell(String.format("%.2f %%", porcentajeNulos));
            
            documento.add(tabla);

            // CONCLUSIÓN
            documento.add(new Paragraph("\n\n"));
            Font fontGanador = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLUE);
            Paragraph pGanador = new Paragraph();
            pGanador.setFont(fontGanador);
            pGanador.setAlignment(Element.ALIGN_CENTER);

            if (esEmpate) {
                pGanador.add("RESULTADO: EMPATE TÉCNICO");
            } else if (ganador != null) {
                pGanador.add("? GANADOR OFICIAL \n\n");
                pGanador.add("La lista '" + ganador.nombreLista.toUpperCase() + "' ha ganado\n");
                pGanador.add("con el " + String.format("%.2f", ganador.porcentaje) + "% de los votos.");
            }
            
            documento.add(pGanador);
            documento.close();
            
            javax.swing.JOptionPane.showMessageDialog(null, "¡PDF creado en el Escritorio!");

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Error PDF: " + e.getMessage());
        }
    }
}