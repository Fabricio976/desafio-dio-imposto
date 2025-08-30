package br.com.exemplo.strategy;

public class Ipi implements ImpostoStrategy {
    private static final double ALIQUOTA = 0.10; // 10%

    @Override
    public double calcular(double valor) {
        return valor * ALIQUOTA;
    }
}