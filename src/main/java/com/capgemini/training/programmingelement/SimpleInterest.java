package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate and time.
 *
 * @author Pari
 * @since 22-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();
        
        System.out.print("Enter rate: ");
        double rate = sc.nextDouble();
        
        System.out.print("Enter time in years: ");
        double time = sc.nextDouble();
        
        double simpleInterest = (principal * rate * time) / 100;
        
        System.out.println("Simple Interest = " + simpleInterest);
        
        sc.close();
    }
}
