
package com.cliente.soap;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.cliente.soap package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ConsultarStatusResponse_QNAME = new QName("http://soapservice.pagare.com/", "consultarStatusResponse");
    private final static QName _RegistrarPagareResponse_QNAME = new QName("http://soapservice.pagare.com/", "registrarPagareResponse");
    private final static QName _RegistrarPagare_QNAME = new QName("http://soapservice.pagare.com/", "registrarPagare");
    private final static QName _ConsultarStatus_QNAME = new QName("http://soapservice.pagare.com/", "consultarStatus");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.cliente.soap
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RegistrarPagare }
     * 
     */
    public RegistrarPagare createRegistrarPagare() {
        return new RegistrarPagare();
    }

    /**
     * Create an instance of {@link ConsultarStatus }
     * 
     */
    public ConsultarStatus createConsultarStatus() {
        return new ConsultarStatus();
    }

    /**
     * Create an instance of {@link ConsultarStatusResponse }
     * 
     */
    public ConsultarStatusResponse createConsultarStatusResponse() {
        return new ConsultarStatusResponse();
    }

    /**
     * Create an instance of {@link RegistrarPagareResponse }
     * 
     */
    public RegistrarPagareResponse createRegistrarPagareResponse() {
        return new RegistrarPagareResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarStatusResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://soapservice.pagare.com/", name = "consultarStatusResponse")
    public JAXBElement<ConsultarStatusResponse> createConsultarStatusResponse(ConsultarStatusResponse value) {
        return new JAXBElement<ConsultarStatusResponse>(_ConsultarStatusResponse_QNAME, ConsultarStatusResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RegistrarPagareResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://soapservice.pagare.com/", name = "registrarPagareResponse")
    public JAXBElement<RegistrarPagareResponse> createRegistrarPagareResponse(RegistrarPagareResponse value) {
        return new JAXBElement<RegistrarPagareResponse>(_RegistrarPagareResponse_QNAME, RegistrarPagareResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RegistrarPagare }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://soapservice.pagare.com/", name = "registrarPagare")
    public JAXBElement<RegistrarPagare> createRegistrarPagare(RegistrarPagare value) {
        return new JAXBElement<RegistrarPagare>(_RegistrarPagare_QNAME, RegistrarPagare.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarStatus }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://soapservice.pagare.com/", name = "consultarStatus")
    public JAXBElement<ConsultarStatus> createConsultarStatus(ConsultarStatus value) {
        return new JAXBElement<ConsultarStatus>(_ConsultarStatus_QNAME, ConsultarStatus.class, null, value);
    }

}
