# Pagarés — Servicio SOAP + Generación de PDF

Mini-sistema para **registrar, consultar, modificar y borrar pagarés** vía **SOAP** en Spring Boot.
Incluye **cliente web** simple en `resources/static/cliente-soap.html` y endpoint para **PDF**.

## Demo
- Cliente web: `http://localhost:8080/cliente-soap.html`
- WSDL: `http://localhost:8080/ws/pagares.wsdl`
- PDF (ejemplo): `http://localhost:8080/pdf/{id}`

## Stack
Java 17 · Spring Boot · Spring-WS · JPA (Repository) · (H2/MySQL/PostgreSQL) · Maven

## Estructura
src/main/java/com/pagare/...
├─ Pagare.java
├─ PagareRepository.java
├─ PagareSoapService.java
├─ PDFController.java
├─ PDFGenerator.java
├─ NumeroALetras.java
└─ WebServiceConfig.java
src/main/resources/static/cliente-soap.html
