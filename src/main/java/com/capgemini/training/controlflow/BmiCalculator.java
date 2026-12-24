package com.capgemini.training.controlflow;

import java.util.Scanner;

class BmiCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the weight in kg: ");
        double weight = input.nextDouble();
        System.out.print("Enter the height in cm: ");
        double heightInCm = input.nextDouble();
        double cmPerMeter = 100;
        double heightInMeter = heightInCm / cmPerMeter;
        double bmi = weight / (heightInMeter * heightInMeter);
        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal";
        } else if (bmi < 40) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Status: " + status);
        input.close();
    }
}
