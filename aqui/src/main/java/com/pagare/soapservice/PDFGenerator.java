package com.pagare.soapservice;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.text.NumberFormat;
import java.util.Locale;

public class PDFGenerator {

    public static byte[] generarPagarePDF(Pagare pagare) {
        try {
            Document document = new Document();
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PdfWriter.getInstance(document, outputStream);

            document.open();

            // Estilos
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.PINK);
            Font fontNormal = FontFactory.getFont(FontFactory.HELVETICA, 12);

            Paragraph titulo = new Paragraph("PAGARÉ", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(new Paragraph("\n"));

            NumberFormat formatoPesos = NumberFormat.getCurrencyInstance(new Locale("es", "MX"));
            String montoTexto = NumeroALetras.convertir((int) Math.round(pagare.getMonto()));

            document.add(new Paragraph("ID del pagaré: " + pagare.getId(), fontNormal));
            document.add(new Paragraph("Monto: " + formatoPesos.format(pagare.getMonto()), fontNormal));
            document.add(new Paragraph("Monto en letra: " + montoTexto + " pesos", fontNormal));
            document.add(new Paragraph("Meses: " + pagare.getMeses(), fontNormal));
            document.add(new Paragraph("Estado: " + pagare.getStatus(), fontNormal));

            document.close();
            return outputStream.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
