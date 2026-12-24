package com.capgemini.training.controlflow;

import java.util.Scanner;

class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the countdown start: ");
        int start = input.nextInt();
        for (int counter = start; counter >= 1; counter--) {
            System.out.println(counter);
        }
        input.close();
    }
}
