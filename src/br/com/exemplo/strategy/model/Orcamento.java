package br.com.exemplo.strategy.model;

import br.com.exemplo.strategy.ImpostoStrategy;

public class Orcamento {
    private double valor;

    public Orcamento(double valor) {
        this.valor = valor;
    }

    public double calcularImposto(ImpostoStrategy imposto) {
        return imposto.calcular(this.valor);
    }

    public double getValor() {
        return valor;
    }
}