package com.capgemini.training.controlflow;

import java.util.Scanner;

class FactorsWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        if (number > 0) {
            System.out.println("The factors of " + number + " (other than itself) are:");
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("The number " + number + " is not a positive integer");
        }
        input.close();
    }
}
