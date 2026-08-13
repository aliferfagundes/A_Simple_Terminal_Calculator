package org.example.calculadora.domain;

import org.example.calculadora.User.UserCommands;

import java.util.ArrayList;
import java.util.List;

public class MultiEquation {
    private List<EquationTypes> equations = new ArrayList<>();
    private List<Double> numbers = new ArrayList<>();

    public MultiEquation() {
        UserCommands u = new UserCommands(equations, numbers);
        double num=0;
        equations.add(EquationTypes.Addition);
        System.out.println(numbers);
        int j = 0;
        for(int i = 0; i < numbers.size(); i++){
            if(i == 0) {
                num = numbers.get(i);
                System.out.println(num);
            }else {
                num = equations.get(j).EquationResultMult(num, numbers.get(i));
                System.out.print(num);
                System.out.println();
                j++;
            }
        }
    }

    public List<EquationTypes> getEquations() {
        return equations;
    }

    public void setEquations(List<EquationTypes> equations) {
        this.equations = equations;
    }

    public List<Double> getNumbers() {
        return numbers;
    }

    public void setNumbers(List<Double> numbers) {
        this.numbers = numbers;
    }
}
