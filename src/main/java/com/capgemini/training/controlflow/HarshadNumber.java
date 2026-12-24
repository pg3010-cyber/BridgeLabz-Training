package com.capgemini.training.controlflow;

import java.util.Scanner;

class HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        if (number > 0) {
            int sum = 0;
            int remainingNumber = number;
            while (remainingNumber != 0) {
                int digit = remainingNumber % 10;
                sum += digit;
                remainingNumber = remainingNumber / 10;
            }
            if (number % sum == 0) {
                System.out.println("Harshad Number");
            } else {
                System.out.println("Not a Harshad Number");
            }
        } else {
            System.out.println("Please enter a positive integer");
        }
        input.close();
    }
}
