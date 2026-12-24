package com.capgemini.training.programmingelement;

import java.util.Scanner;


public class FahrenheitToCelsius {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Subtract 32 first, so the brackets are needed
        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        System.out.println("The " + fahrenheit + " fahrenheit is "
                + celsiusResult + " celsius");

        input.close();
    }
}