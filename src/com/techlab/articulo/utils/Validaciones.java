package com.techlab.articulo.utils;

public final class Validaciones {

    private Validaciones() {
    }

    public static boolean validarTextoNoVacio(String texto) {
        if (texto == null) {
            return false;
        }

        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isWhitespace(texto.charAt(i))) {
                return true;
            }
        }

        return false;
    }

    public static boolean validarLongitudMaxima(String texto, int maximo) {
        return texto != null && maximo >= 0 && texto.length() <= maximo;
    }

    public static boolean validarNoNegativo(int valor) {
        return valor >= 0;
    }

    public static boolean validarNoNegativo(double valor) {
        return valor >= 0;
    }
}
