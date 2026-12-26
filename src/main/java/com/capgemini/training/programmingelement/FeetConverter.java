package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a distance in feet to yards and miles (Level 2, Program 4).
 *
 * @author Pari
 * @since 23-12-2026
 */
public class FeetConverter {

    public static void main(String[] args) {
        int feetPerYard = 3;
        int yardsPerMile = 1760;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Convert feet to yards first, then yards to miles
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance in yards is " + distanceInYards
                + " while the distance in miles is " + distanceInMiles);

        input.close();
    }
}