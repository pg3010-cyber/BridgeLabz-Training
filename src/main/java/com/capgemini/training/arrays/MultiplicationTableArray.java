package com.capgemini.training.arrays;

import java.util.Scanner;

public class MultiplicationTableArray {

    public static void main(String[] args) {
        int tableSize = 10;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Array to store the 10 results
        int[] table = new int[tableSize];

        // Position 0 stores number * 1, so multiply by i + 1
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        // Display the results from the array
        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + table[i]);
        }

        input.close();
    }
}