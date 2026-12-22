package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a distance from kilometers to miles.
 *
 * @author Pari
 * @since 22-12-2026
 */
public class KilometersToMiles {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter distance in kilometers: ");
        double kilometers = sc.nextDouble();
        
        double miles = kilometers * 0.621371;
        
        System.out.println(kilometers + " km = " + miles + " miles");
        
        sc.close();
    }
}
