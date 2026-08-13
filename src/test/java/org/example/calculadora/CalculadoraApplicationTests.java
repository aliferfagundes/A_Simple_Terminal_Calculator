package org.example.calculadora;

import net.bytebuddy.implementation.bytecode.Addition;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import org.example.calculadora.User.UserCommands;
import org.example.calculadora.domain.Equation;
import org.example.calculadora.domain.EquationTypes;
import org.example.calculadora.domain.MultiEquation;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootTest
class CalculadoraApplicationTests  {
    public static void main(String[] args) {
        EquationTypes eq = EquationTypes.Division;
        Equation e = new Equation(12,23,eq);
        System.out.println(e.toString());

        MultiEquation me = new MultiEquation();
    }
}
