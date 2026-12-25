package com.capgemini.training.arrays;

import java.util.Scanner;


public class YoungestAndTallestArray {

    public static void main(String[] args) {
        String[] names = {"Amar", "Akbar", "Anthony"};

        Scanner input = new Scanner(System.in);

        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter the age of " + names[i] + ": ");
            ages[i] = input.nextInt();

            System.out.print("Enter the height of " + names[i] + " in cm: ");
            heights[i] = input.nextDouble();

            if (ages[i] <= 0 || heights[i] <= 0) {
                System.out.println("Invalid input, enter the details again");
                i--;
            }
        }

        int youngest = 0;
        int tallest = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }

        System.out.println("The youngest friend is " + names[youngest] + " with age " + ages[youngest]);
        System.out.println("The tallest friend is " + names[tallest] + " with height " + heights[tallest] + " cm");

        input.close();
    }
}