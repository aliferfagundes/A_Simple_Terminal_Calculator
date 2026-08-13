package org.example.calculadora.domain;

public class Equation {
    double num;
    double num2;
    double result;
    EquationTypes eq;

    public Equation(double num, double num2, EquationTypes eq ) {
        this.num = num;
        this.num2 = num2;
        this.eq = eq;
        this.result = eq.EquationResult(this.num, this.num2);
    }

    @Override
    public String toString() {
        return num + eq.TIPO + num2 +"=" + result;
    }
}
