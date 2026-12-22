package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates the volume of a cylinder from its radius and height.
 *
 * @author Pari
 * @since 22-12-2026
 */
public class VolumeOfCylinder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        
        System.out.print("Enter height: ");
        double height = sc.nextDouble();
        
        double volume = Math.PI * radius * radius * height;
        
        System.out.println("Volume of cylinder = " + volume);
        
        sc.close();
    }
}
