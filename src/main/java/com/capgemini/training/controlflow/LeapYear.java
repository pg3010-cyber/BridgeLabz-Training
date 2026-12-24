package com.capgemini.training.controlflow;

import java.util.Scanner;

class LeapYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = input.nextInt();
        int gregorianStartYear = 1582;
        System.out.println("Using multiple if else statements:");
        if (year < gregorianStartYear) {
            System.out.println("Please enter a year from " + gregorianStartYear + " onwards");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        System.out.println("Using a single if statement:");
        if (year >= gregorianStartYear && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year (or is before " + gregorianStartYear + ")");
        }
        input.close();
    }
}
