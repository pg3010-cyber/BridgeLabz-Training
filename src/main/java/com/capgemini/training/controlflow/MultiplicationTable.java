package com.capgemini.training.controlflow;

import java.util.Scanner;

class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int start = 6;
        int end = 9;
        for (int i = start; i <= end; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }
        input.close();
    }
}
