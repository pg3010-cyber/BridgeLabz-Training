package com.capgemini.training.arrays;

import java.util.Scanner;

public class SumOfArrayNumbers {
    
    public static void main(String[] args){
        int maxNumbers = 10;
        
        Scanner input = new Scanner(System.in);
        
        double[] numbers = new double[maxNumbers];
        double total = 0.0;
        int index = 0;
        
        while (true){
        
            if (index == numbers.length){
                break;
            }
            
            System.out.print("Enter a number (0 or negative to stop): ");
            double number = input.nextDouble();
            
            if (number <= 0){
                break;
            }
                
            numbers[index] = number;
            index++;
        }
        
        System.out.println("The numbers are:");
        for (int i = 0; i < index; i++){
            System.out.println(numbers[i]);
            total += numbers[i];
            
        }
        
        System.out.println("The sum of all numbers is " + total);
        
        input.close();
    }
}