package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the area of a circle from its radius.
 *
 * @author Pari
 * @since 21-12-2026
 */
public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        
        double area = Math.PI * radius * radius;
        
        System.out.println("Area of circle = " + area);
        
        sc.close();
    }
}
