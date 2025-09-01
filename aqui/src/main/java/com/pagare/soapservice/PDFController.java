package com.pagare.soapservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

@RestController
public class PDFController {

    @Autowired
    private PagareRepository pagareRepository;

    @GetMapping("/generar-pdf")
    public void generarPDF(@RequestParam("id") Long id, HttpServletResponse response) throws IOException {
        Optional<Pagare> optional = pagareRepository.findById(id);
        if (optional.isEmpty()) {
            response.setContentType("text/plain");
            response.getWriter().write("Pagaré no encontrado");
            return;
        }

        Pagare pagare = optional.get();
        byte[] pdfBytes;
        try {
            pdfBytes = PDFGenerator.generarPagarePDF(pagare);
        } catch (Exception e) {
            response.setContentType("text/plain");
            response.getWriter().write("Error al generar PDF: " + e.getMessage());
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=pagare_" + id + ".pdf");
        response.getOutputStream().write(pdfBytes);
    }
}
