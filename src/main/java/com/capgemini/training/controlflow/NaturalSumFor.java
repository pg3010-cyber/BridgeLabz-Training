package com.capgemini.training.controlflow;

import java.util.Scanner;

class NaturalSumFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / 2;
            long loopSum = 0;
            for (int i = 1; i <= number; i++) {
                loopSum += i;
            }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);
            if (formulaSum == loopSum) {
                System.out.println("Both computations are correct and give the same result");
            } else {
                System.out.println("The two computations give different results");
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}
