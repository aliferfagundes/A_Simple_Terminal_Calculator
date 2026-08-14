package org.example.calculadora.User;

import org.example.calculadora.domain.Equation;
import org.example.calculadora.domain.EquationTypes;
import org.example.calculadora.domain.MultiEquation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserCommands {


    public UserCommands(List<EquationTypes> equationTypes, List<Double> numbers) {
        User(equationTypes, numbers);
    }

    private void User(List<EquationTypes> equations,List<Double> numbers ) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        boolean valid = true;
        int loop = 1;
        do {
            System.out.println("UserCommands");
            System.out.println("Write a number");
            numbers.add(sc.nextDouble());
            do {
                valid = true;
            System.out.println("Write the number how represent what type of equation do you want\n1.Addition\n2.Multiplication\n3.Division\n4.Subtraction\nWrite 0 to Stop");
            int menu = sc.nextInt();

                switch (menu) {
                    case 1:
                        equations.add(EquationTypes.Addition);
                        break;
                    case 2:
                        equations.add(EquationTypes.Multiplication);
                        break;
                    case 3:
                        equations.add(EquationTypes.Division);
                        break;
                    case 4:
                        equations.add(EquationTypes.Subtraction);
                        break;
                    case 0:
                        loop = 0;
                        break;
                    default:
                        System.out.println("Invalid input");
                        valid =  false;
                }
            }while(!valid);
        }while(loop !=0);
    }
}
