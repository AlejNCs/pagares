package com.pagare.soapservice;

public class NumeroALetras {

    private static final String[] UNIDADES = {
        "", "UN", "DOS", "TRES", "CUATRO", "CINCO",
        "SEIS", "SIETE", "OCHO", "NUEVE", "DIEZ",
        "ONCE", "DOCE", "TRECE", "CATORCE", "QUINCE",
        "DIECISÉIS", "DIECISIETE", "DIECIOCHO", "DIECINUEVE", "VEINTE"
    };

    private static final String[] DECENAS = {
        "VEINTI", "TREINTA", "CUARENTA", "CINCUENTA",
        "SESENTA", "SETENTA", "OCHENTA", "NOVENTA"
    };

    private static final String[] CENTENAS = {
        "", "CIENTO", "DOSCIENTOS", "TRESCIENTOS", "CUATROCIENTOS",
        "QUINIENTOS", "SEISCIENTOS", "SETECIENTOS", "OCHOCIENTOS", "NOVECIENTOS"
    };

    // Este método estático es el que se debe usar para convertir a letras
    public static String convertir(int numero) {
        if (numero == 0) return "CERO";
        if (numero <= 20) return UNIDADES[numero];
        if (numero < 100) {
            String decena = DECENAS[(numero / 10) - 2];
            String unidad = numero % 10 != 0 ? " Y " + UNIDADES[numero % 10] : "";
            return decena + unidad;
        }
        if (numero < 1000) {
            String centena = CENTENAS[numero / 100];
            String resto = numero % 100 != 0 ? " " + convertir(numero % 100) : "";
            return centena + resto;
        }
        if (numero < 1000000) {
            String miles = convertir(numero / 1000) + " MIL";
            String resto = numero % 1000 != 0 ? " " + convertir(numero % 1000) : "";
            return miles + resto;
        }
        return "NÚMERO DEMASIADO GRANDE";
    }
}
