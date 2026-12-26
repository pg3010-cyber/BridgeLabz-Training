package com.capgemini.training.programmingelement;

import java.util.Scanner;


public class TriangleArea {

    public static void main(String[] args) {
        double cmPerInch = 2.54;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the base in cm: ");
        double base = input.nextDouble();

        System.out.print("Enter the height in cm: ");
        double height = input.nextDouble();
        
        double areaInSqCm = 0.5 * base * height;

        double areaInSqInches = areaInSqCm / (cmPerInch * cmPerInch);

        System.out.println("The Area of the triangle in sq in is " + areaInSqInches
                + " and sq cm is " + areaInSqCm);

        input.close();
    }
}