package com.test.junit.mockito;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ParseadorTest {
    
    private Parseador parser = new Parseador();

    @Test
    public void getParte1(){
        parser.parse("2x + 3 = 7");
        assertEquals(2.3, parser.getParte1(), 0.0);
    }

    @Test
    public void getParte2(){
        parser.parse("2x + 3 = 7");
        assertEquals(3.0, parser.getParte2(), 0.0);
    }

    @Test
    public void getParte3(){
        parser.parse("2x + 3 = 7");
        assertEquals(7.0, parser.getParte3(), 0.0);
    }

    @Test
    public void getOperador(){
        parser.parse("2x + 3 = 7");
        assertEquals('+', parser.getOperador());
    }



}
