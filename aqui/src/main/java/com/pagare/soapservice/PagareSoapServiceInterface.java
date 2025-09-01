package com.pagare.soapservice;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(targetNamespace = "http://soapservice.pagare.com/")
public interface PagareSoapServiceInterface {

    @WebMethod
    String registrarPagare(
        @WebParam(name = "monto") Double monto,
        @WebParam(name = "meses") Integer meses
    );

    @WebMethod
    String consultarStatus(
        @WebParam(name = "id") Long id
    );

    @WebMethod
    String modificarPagare(
        @WebParam(name = "id") Long id,
        @WebParam(name = "monto") Double monto,
        @WebParam(name = "meses") Integer meses,
        @WebParam(name = "status") String status
    );

    @WebMethod
    String borrarPagare(
        @WebParam(name = "id") Long id
    );
}
