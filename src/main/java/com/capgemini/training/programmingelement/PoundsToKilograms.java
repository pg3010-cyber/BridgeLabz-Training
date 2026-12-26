package com.capgemini.training.programmingelement;

import java.util.Scanner;


public class PoundsToKilograms {

    public static void main(String[] args) {
        double poundsPerKg = 2.2;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the weight in pounds: ");
        double weightInPounds = input.nextDouble();

        double weightInKg = weightInPounds / poundsPerKg;

        System.out.println("The weight of the person in pound is " + weightInPounds
                + " and in kg is " + weightInKg);

        input.close();
    }
}