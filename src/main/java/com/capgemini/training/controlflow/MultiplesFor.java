package com.capgemini.training.controlflow;

import java.util.Scanner;

class MultiplesFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int limit = 100;
        if (number > 0 && number < limit) {
            System.out.println("The multiples of " + number + " are:");
            for (int i = limit; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than " + limit);
        }
        input.close();
    }
}
