package com.capgemini.training.controlflow;

import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter the years of service: ");
        int yearsOfService = input.nextInt();
        double bonusPercent = 5;
        int minimumYears = 5;
        double bonus = 0;
        if (yearsOfService > minimumYears) {
            bonus = salary * bonusPercent / 100;
        }
        System.out.println("The bonus amount is " + bonus);
        input.close();
    }
}
