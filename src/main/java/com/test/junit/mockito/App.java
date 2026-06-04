package com.test.junit.mockito;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String ecu1 = "2x + 3 = 7";
        EcuacionPrimerGrado ecuacion = new EcuacionPrimerGrado();
        double resultado = ecuacion.resolver(ecu1);
        System.out.println( "Hello World!" );
        System.out.println( "Resultado: " + resultado );
    }
}
