package com.capgemini.training.controlflow;

import java.util.Scanner;

class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = input.nextInt();
        int gregorianStartYear = 1582;
        if (year >= gregorianStartYear && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year (or is before " + gregorianStartYear + ")");
        }
        input.close();
    }
}
