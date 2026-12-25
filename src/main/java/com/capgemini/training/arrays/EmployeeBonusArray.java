package com.capgemini.training.arrays;

import java.util.Scanner;

public class EmployeeBonusArray {

    public static void main(String[] args) {
        int numberOfEmployees = 10;

        Scanner input = new Scanner(System.in);

        double[] salary = new double[numberOfEmployees];
        double[] yearsOfService = new double[numberOfEmployees];
        double[] bonus = new double[numberOfEmployees];
        double[] newSalary = new double[numberOfEmployees];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salary.length; i++) {
            System.out.print("Enter the salary of employee " + (i + 1) + ": ");
            salary[i] = input.nextDouble();

            System.out.print("Enter the years of service of employee " + (i + 1) + ": ");
            yearsOfService[i] = input.nextDouble();

            if (salary[i] <= 0 || yearsOfService[i] < 0) {
                System.out.println("Invalid input, enter the details again");
                i--;
            }
        }

        for (int i = 0; i < salary.length; i++) {
            if (yearsOfService[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }

            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        for (int i = 0; i < salary.length; i++) {
            System.out.printf("Employee %d: old salary %.2f, bonus %.2f, new salary %.2f%n",
                    i + 1, salary[i], bonus[i], newSalary[i]);
        }

        System.out.printf("Total bonus: %.2f%n", totalBonus);
        System.out.printf("Total old salary: %.2f%n", totalOldSalary);
        System.out.printf("Total new salary: %.2f%n", totalNewSalary);

        input.close();
    }
}