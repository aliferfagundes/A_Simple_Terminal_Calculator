package org.example.calculadora.domain;

public enum EquationTypes
{
    Multiplication("*") {
        @Override
        protected double EquationResult(double num1, double num2) {
            double result = num1 * num2;
            return result;
        }

        @Override
        protected double EquationResultMult(double num1, double num2) {
            double result = num1 * num2;
            return result;
        }

        @Override
        protected Integer EquationResultMult(Integer num1, Integer num2) {
            Integer result = num1 * num2;
            return result;
        }
    },



    Addition("+"){
        @Override
        protected double EquationResult(double num1, double num2) {
            double result = num1 + num2;
            return result;
        }
        @Override
        protected Integer EquationResultMult(Integer num1, Integer num2) {
            Integer result = num1 + num2;
            return result;
        }

        @Override
        protected double EquationResultMult(double num1, double num2) {
            double result = num1 + num2;
            return result;
        }
    },



    Subtraction("-"){
        @Override
        protected double EquationResultMult(double num1, double num2) {
            double result = num1 - num2;
            return result;
        }
        @Override
        protected double EquationResult(double num1, double num2) {
            double result = num1 - num2;
            return result;

        }

        @Override
        protected Integer EquationResultMult(Integer num1, Integer num2) {
            Integer result = num1 - num2;
            return result;
        }
    },



    Division("/"){
        @Override
        protected double EquationResult(double num1, double num2) {
            double result = num1 / num2;
            return result;
        }

        @Override
        protected Integer EquationResultMult(Integer num1, Integer num2) {
            Integer result = num1 / num2;
            return result;
        }

        @Override
        protected double EquationResultMult(double num1, double num2) {
            double result = num1 / num2;
            return result;
        }
    };
    public final String TIPO;
    protected abstract double EquationResult(double num1, double num2);
    protected abstract Integer EquationResultMult(Integer num1, Integer num2);
    protected abstract double EquationResultMult(double num1, double num2);
    EquationTypes(String valor){
        this.TIPO = valor;
    }
}
