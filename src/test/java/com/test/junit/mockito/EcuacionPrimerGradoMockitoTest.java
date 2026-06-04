package com.test.junit.mockito;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.Silent.class)
public class EcuacionPrimerGradoMockitoTest {

	@InjectMocks
	private EcuacionPrimerGrado ecuacionPrimerGrado;

	@Mock
	private Parseador parseador;
    

    @Test
	public void solucionaEcuacionConMenos() {
		String ecuacion = "2x - 1 = 0";
        parseador.parse(ecuacion);

		when(parseador.getParte1()).thenReturn(2.0);
		when(parseador.getParte2()).thenReturn(-1.0);
		when(parseador.getParte3()).thenReturn(0.0);

        ecuacionPrimerGrado = new EcuacionPrimerGrado();
	    Double result = ecuacionPrimerGrado.resolver(ecuacion);

		Double valueExpected = 0.5;

		assertEquals(valueExpected, result);
	}   

    @Test
	public void solucionaEcuacionConMas() {
		String ecuacion = "2x + 1 = 0";
        parseador.parse(ecuacion);

		when(parseador.getParte1()).thenReturn(2.0);
		when(parseador.getParte2()).thenReturn(1.0);
		when(parseador.getParte3()).thenReturn(0.0);

        ecuacionPrimerGrado = new EcuacionPrimerGrado();
	    Double result = ecuacionPrimerGrado.resolver(ecuacion);

		Double valueExpected = -0.5;

		assertEquals(valueExpected, result);
	} 

}
