package com.capgemini.training.arrays;

import java.util.Scanner;

public class TableSixToNine {

    public static void main(String[] args){
        int start = 6;
        int end = 9;
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        
        int[] multiplicationResult = new int[end - start + 1];
        
        for (int i = start; i <= end; i++){
            multiplicationResult[i - start] = number * i;
        }
        
        for (int i = start; i <= end; i++){
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - start]);
        }
        input.close();
    }
}