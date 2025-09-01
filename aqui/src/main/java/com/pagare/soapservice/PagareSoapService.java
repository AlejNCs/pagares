package com.pagare.soapservice;

import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@WebService(
    serviceName = "PagareSoapServiceService",
    portName = "PagareSoapServicePort",
    targetNamespace = "http://soapservice.pagare.com/",
    endpointInterface = "com.pagare.soapservice.PagareSoapServiceInterface"
)
@Service
public class PagareSoapService implements PagareSoapServiceInterface {

    @Autowired
    private PagareRepository pagareRepository;

    @Override
    public String registrarPagare(Double monto, Integer meses) {
        Pagare p = new Pagare();
        p.setMonto(monto);
        p.setMeses(meses);
        p.setStatus("pendiente");
        pagareRepository.save(p);
        //  Aquí se genera el PDF
        try {
            PDFGenerator.generarPagarePDF(p);
        } catch (Exception e) {
            return "Error al generar el PDF del pagaré: " + e.getMessage();
        }
        return "Pagaré registrado con ID: " + p.getId();
    }
    @Override
    public String consultarStatus(Long id) {
        Optional<Pagare> pagare = pagareRepository.findById(id);
        return pagare.map(Pagare::getStatus).orElse("Pagaré no encontrado");
    }
    @Override
    public String modificarPagare(Long id, Double monto, Integer meses, String nuevoStatus) {
        Optional<Pagare> optional = pagareRepository.findById(id);
        if (optional.isPresent()) {
            Pagare pagare = optional.get();
            pagare.setMonto(monto);
            pagare.setMeses(meses);
            pagare.setStatus(nuevoStatus);
            pagareRepository.save(pagare);
            // Regenerar el PDF con los nuevos datos
            try {
                PDFGenerator.generarPagarePDF(pagare);
            } catch (Exception e) {
                return "Pagaré actualizado pero falló la generación de PDF: " + e.getMessage();
            }

            return "Pagaré actualizado correctamente.";
        } else {
            return "Pagaré no encontrado.";
        }
    }
    @Override
    public String borrarPagare(Long id) {
        if (pagareRepository.existsById(id)) {
            pagareRepository.deleteById(id);
            return "Pagaré eliminado con éxito.";
        } else {
            return "Pagaré no encontrado.";
        }
    }
}
