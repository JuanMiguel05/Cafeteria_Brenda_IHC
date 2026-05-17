package com.cafeteria.cafeteriafx;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GeneradorTicket {

    // Genera el PDF igual que en Python con formato termico de 80mm
    public static String generarTicket(List<Producto> carrito) throws Exception {
        LocalDateTime ahora = LocalDateTime.now();
        String nombreArchivo = "Ticket_Compra_" +
                ahora.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".pdf";

        // Tamaño de pagina termico: 80mm de ancho
        float anchoMM  = mmToPt(80);
        float altoMM   = mmToPt(100 + carrito.size() * 14);
        Rectangle tamano = new Rectangle(anchoMM, altoMM);

        Document documento = new Document(tamano, mmToPt(5), mmToPt(5),
                mmToPt(5), mmToPt(5));
        PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
        documento.open();

        // Fuentes
        Font fuenteTitulo  = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        Font fuenteNormal  = new Font(Font.FontFamily.HELVETICA, 8,  Font.NORMAL);
        Font fuenteCourier = new Font(Font.FontFamily.COURIER,   9,  Font.NORMAL);
        Font fuenteTotal   = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD);

        // Titulo
        Paragraph titulo = new Paragraph("CAFETERIA CUUT", fuenteTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        documento.add(titulo);

        // Fecha
        String fechaStr = ahora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Paragraph fecha = new Paragraph("Fecha: " + fechaStr, fuenteNormal);
        fecha.setAlignment(Element.ALIGN_CENTER);
        documento.add(fecha);

        // Linea separadora
        documento.add(new Paragraph("------------------------------------------------", fuenteNormal));

        // Tabla de productos
        PdfPTable tabla = new PdfPTable(2);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{70, 30});
        tabla.setSpacingBefore(4);

        for (Producto p : carrito) {
            // Columna nombre
            PdfPCell celdaNombre = new PdfPCell(
                    new Phrase(p.getNombre(), fuenteCourier));
            celdaNombre.setBorder(Rectangle.NO_BORDER);
            celdaNombre.setPadding(2);
            tabla.addCell(celdaNombre);

            // Columna precio
            PdfPCell celdaPrecio = new PdfPCell(
                    new Phrase(p.getPrecioFormateado(), fuenteCourier));
            celdaPrecio.setBorder(Rectangle.NO_BORDER);
            celdaPrecio.setHorizontalAlignment(Element.ALIGN_RIGHT);
            celdaPrecio.setPadding(2);
            tabla.addCell(celdaPrecio);
        }
        documento.add(tabla);

        // Linea separadora
        documento.add(new Paragraph("------------------------------------------------", fuenteNormal));

        // Total
        double total = carrito.stream().mapToDouble(Producto::getPrecio).sum();
        PdfPTable tablaTotal = new PdfPTable(2);
        tablaTotal.setWidthPercentage(100);
        tablaTotal.setWidths(new float[]{70, 30});

        PdfPCell celdaTotalLabel = new PdfPCell(new Phrase("TOTAL:", fuenteTotal));
        celdaTotalLabel.setBorder(Rectangle.NO_BORDER);
        celdaTotalLabel.setPadding(4);
        tablaTotal.addCell(celdaTotalLabel);

        PdfPCell celdaTotalValor = new PdfPCell(
                new Phrase(String.format("$%.2f", total), fuenteTotal));
        celdaTotalValor.setBorder(Rectangle.NO_BORDER);
        celdaTotalValor.setHorizontalAlignment(Element.ALIGN_RIGHT);
        celdaTotalValor.setPadding(4);
        tablaTotal.addCell(celdaTotalValor);

        documento.add(tablaTotal);

        // Mensaje final
        Paragraph gracias = new Paragraph("\nGracias por su visita!", fuenteNormal);
        gracias.setAlignment(Element.ALIGN_CENTER);
        documento.add(gracias);

        documento.close();
        return nombreArchivo;
    }

    // Convierte milimetros a puntos (unidad de iText)
    private static float mmToPt(float mm) {
        return mm * 2.834646f;
    }
}