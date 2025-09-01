package com.cliente;

import com.cliente.soap.PagareSoapServiceService;
import com.cliente.soap.PagareSoapServiceInterface;

public class ClienteSOAP {
    public static void main(String[] args) {
        // Crear el servicio y el puerto
        PagareSoapServiceService service = new PagareSoapServiceService();
        PagareSoapServiceInterface port = service.getPagareSoapServicePort();

        // Llamar al método registrarPagare
        String resultado = port.registrarPagare(12000.0, 6);
        System.out.println("Resultado al registrar pagaré: " + resultado);

        // Llamar al método consultarStatus
        String status = port.consultarStatus(1L);
        System.out.println("Estatus del pagaré con ID 1: " + status);
    }
}
