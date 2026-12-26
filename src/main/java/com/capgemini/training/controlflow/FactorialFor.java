package com.capgemini.training.controlflow;

import java.util.Scanner;

class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();
        int maxNumber = 20;
        if (number > 0 && number <= maxNumber) {
            long factorial = 1;
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }
            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number from 1 to " + maxNumber);
        }
        input.close();
    }
}
