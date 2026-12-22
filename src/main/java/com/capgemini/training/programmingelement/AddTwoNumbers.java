package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the sum of two numbers entered by the user.
 *
 * @author Pari
 * @since 20-12-2026
 */
public class AddTwoNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double firstNumber = sc.nextDouble();

        System.out.print("Enter second number: ");
        double secondNumber = sc.nextDouble();

        double sum = firstNumber + secondNumber;
        System.out.println("Sum = " + sum);

        sc.close();
    }
}
