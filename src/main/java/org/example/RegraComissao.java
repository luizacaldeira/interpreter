package org.example;

public class RegraComissao {

    public static String formula = "valor * 5 / 100 + bonus";

    public static double calcularComissao(double valor, double bonus) {
        String expressao;
        expressao = formula.replace("valor", Double.toString(valor));
        expressao = expressao.replace("bonus", Double.toString(bonus));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}