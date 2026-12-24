package com.capgemini.training.controlflow;

import java.util.Scanner;

class DigitCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int count = 0;
        int remainingNumber = number;
        do {
            remainingNumber = remainingNumber / 10;
            count++;
        } while (remainingNumber != 0);
        System.out.println("The number of digits in " + number + " is " + count);
        input.close();
    }
}
