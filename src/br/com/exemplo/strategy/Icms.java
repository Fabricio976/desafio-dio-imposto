package br.com.exemplo.strategy;

public class Icms implements ImpostoStrategy {
    private static final double ALIQUOTA = 0.18; // 18%

    @Override
    public double calcular(double valor) {
        return valor * ALIQUOTA;
    }
}