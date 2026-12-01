package org.example;

public class Venda {
    private double valor;
    private double bonus;

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double calcularComissao() {
        return RegraComissao.calcularComissao(this.valor, this.bonus);
    }
}
