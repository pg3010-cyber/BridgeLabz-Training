package com.capgemini.training.controlflow;

import java.util.Scanner;

class DivisibleByFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int divisor = 5;
        boolean isDivisible = number % divisor == 0;
        System.out.println("Is the number " + number + " divisible by " + divisor + "? " + isDivisible);
        input.close();
    }
}
