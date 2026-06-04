package com.test.junit.mockito;

public class Parseador {

    private Double parte1;
    private Double parte2;
    private Double parte3;
    private char operador;

    // ax + b = c
    public void parse (String ecuacion) {
        String[] partes = ecuacion.split("=");

        if (partes.length>1 ) {
            parte3 = Double.parseDouble(partes[1].trim());
            operador = partes[0].indexOf("+") != -1 ? '+' : '-';
            String[] first = partes[0].split("\\"+operador);
            parte1 = Double.parseDouble(first[0].trim().replace("x", "").trim());
            parte2 = Double.parseDouble(first[1].trim());
        }
    }

    public Double getParte1() {
        return parte1;
    }

    public Double getParte2() {
        return parte2;
    }

    public Double getParte3() {
        return parte3;
    }

    public char getOperador() {
        return operador;
    }

}