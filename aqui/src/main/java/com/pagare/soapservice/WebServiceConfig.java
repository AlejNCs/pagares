package com.pagare.soapservice;

import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebServiceConfig {

    private final PagareSoapServiceInterface pagareSoapService;

    public WebServiceConfig(PagareSoapServiceInterface pagareSoapService) {
        this.pagareSoapService = pagareSoapService;
    }

    @Bean
    public Endpoint endpoint(Bus bus) {
        EndpointImpl endpoint = new EndpointImpl(bus, pagareSoapService);
        endpoint.publish("/pagare");
        return endpoint;
    }
}
