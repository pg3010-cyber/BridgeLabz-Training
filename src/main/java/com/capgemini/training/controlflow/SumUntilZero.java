package com.capgemini.training.controlflow;

import java.util.Scanner;

class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();
        while (value != 0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }
        System.out.println("The total is " + total);
        input.close();
    }
}
