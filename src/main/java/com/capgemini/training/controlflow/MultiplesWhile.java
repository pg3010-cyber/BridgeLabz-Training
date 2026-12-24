package com.capgemini.training.controlflow;

import java.util.Scanner;

class MultiplesWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int limit = 100;
        if (number > 0 && number < limit) {
            System.out.println("The multiples of " + number + " are:");
            int counter = limit;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Please enter a positive integer less than " + limit);
        }
        input.close();
    }
}
