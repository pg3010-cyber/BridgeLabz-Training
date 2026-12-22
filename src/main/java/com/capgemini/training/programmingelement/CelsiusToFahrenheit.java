package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature from Celsius to Fahrenheit.
 *
 * @author Pari
 * @since 20-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        
        double fahrenheit = (celsius * 9.0 / 5) + 32;
        
        System.out.println(celsius + " Celsius = " + fahrenheit + " Fahrenheit");
        
        sc.close();
    }
}
