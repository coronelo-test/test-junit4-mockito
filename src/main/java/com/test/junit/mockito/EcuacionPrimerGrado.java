package com.test.junit.mockito;

public class EcuacionPrimerGrado {


    private Parseador parser = new Parseador();
    
    /* ax + b = c o ax - b = c
    solucion: x = (c - b) / a
    */
    public double resolver(String ecuacion) {
        parser.parse(ecuacion);
        Double a = parser.getParte1();
        Double b = parser.getParte2();
        Double c = parser.getParte3();
        char operador = parser.getOperador();

        if (operador == '+') {
            return (c - b) / a;
        } else {
            return (c + b) / a;
        }
    }
    
}
