package com.test.junit.mockito;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class EcuacionPrimerGradoTest {

    EcuacionPrimerGrado ecuacion = new EcuacionPrimerGrado();

    @Test
    public void solucionaEcuacionConMenos() {
        String ecu1 = "2x - 1 = 0";
        EcuacionPrimerGrado ecuacion = new EcuacionPrimerGrado();
        double resultado = ecuacion.resolver(ecu1);
        assertEquals(0.5, resultado, 0.0);
    }


    @Test
    public void solucionaEcuacionConMas() {
        String ecu1 = "2x + 1 = 0";
        EcuacionPrimerGrado ecuacion = new EcuacionPrimerGrado();
        double resultado = ecuacion.resolver(ecu1);
        assertEquals(-0.5, resultado, 0.0);
    }

    @Test
    public void solucionaEcuacionParte3Cero() {
        String ecu1 = "2x - 3 = 0";
        EcuacionPrimerGrado ecuacion = new EcuacionPrimerGrado();
        double resultado = ecuacion.resolver(ecu1);
        assertEquals(1.5, resultado, 0.0);
    }    


    @Test
    public void solucionaEcuacionParte3MayorCero() {
        String ecu1 = "2x + 4 = 10";
        EcuacionPrimerGrado ecuacion = new EcuacionPrimerGrado();
        double resultado = ecuacion.resolver(ecu1);
        assertEquals(3.0, resultado, 0.0);
    }  
}
