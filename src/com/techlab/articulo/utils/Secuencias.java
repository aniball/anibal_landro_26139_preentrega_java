package com.techlab.articulo.utils;

public final class Secuencias {

    private static int secuenciaArticulo = 1; 
    private static int secuenciaCategoria = 1;

    private Secuencias() {
    }

    public static int generarCodigoArticulo() {
        return secuenciaArticulo++;
    }

    public static int generarCodigoCategoria() {
        return secuenciaCategoria++;
    }
}
