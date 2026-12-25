package com.capgemini.training.arrays;

import java.util.Scanner;

public class MeanHeight {

    public static void main(String[] args) {
        int numberOfPlayers = 11;

        Scanner input = new Scanner(System.in);

        double[] heights = new double[numberOfPlayers];
        double sum = 0.0;

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter the height of player " + (i + 1) + " in cm: ");
            heights[i] = input.nextDouble();
        }

        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        double meanHeight = sum / heights.length;

        System.out.println("The mean height of the football team is " + meanHeight + " cm");

        input.close();
    }
}