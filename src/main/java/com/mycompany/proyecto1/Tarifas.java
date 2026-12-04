package com.mycompany.proyecto1;

/** Cálculo de cobros enteros para la demostración. */
public final class Tarifas {
    private Tarifas() {}
    public static int calcular(int precioHora, int minutos) {
        if (precioHora < 0 || minutos <= 0) throw new IllegalArgumentException("Tarifa o tiempo inválido");
        return Math.toIntExact(Math.round((double) precioHora * minutos / 60));
    }
}
