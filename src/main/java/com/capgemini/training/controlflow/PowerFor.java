package com.capgemini.training.controlflow;

import java.util.Scanner;

class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number and the power: ");
        int number = input.nextInt();
        int power = input.nextInt();
        if (number > 0 && power > 0) {
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers only");
        }
        input.close();
    }
}
