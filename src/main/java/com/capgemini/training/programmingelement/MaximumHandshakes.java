package com.capgemini.training.programmingelement;

import java.util.Scanner;


public class MaximumHandshakes {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        // Each handshake is shared by two students, so divide by 2
        int handshakes = numberOfStudents * (numberOfStudents - 1) / 2;

        System.out.println("The maximum number of handshakes among "
                + numberOfStudents + " students is " + handshakes);

        input.close();
    }
}