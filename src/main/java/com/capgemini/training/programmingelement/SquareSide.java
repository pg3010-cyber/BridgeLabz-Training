package com.capgemini.training.programmingelement;

import java.util.Scanner;


public class SquareSide {

    public static void main(String[] args) {
        int numberOfSides = 4;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        // Perimeter = 4 * side, so side = perimeter / 4
        double side = perimeter / numberOfSides;

        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        input.close();
    }
}