package com.capgemini.training.arrays;

import java.util.Scanner;

public class ReverseNumberArray {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Error: enter a positive number");
            input.close();
            return;
        }

        int count = 0;
        int temp = number;
        while (temp != 0) {
            temp = temp / 10;
            count++;
        }

        int[] digits = new int[count];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number = number / 10;
        }

        int[] reversedDigits = new int[count];
        for (int i = 0; i < reversedDigits.length; i++) {
            reversedDigits[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed number: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();

        input.close();
    }
}