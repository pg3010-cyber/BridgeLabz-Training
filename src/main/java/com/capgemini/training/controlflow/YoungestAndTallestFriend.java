package com.capgemini.training.controlflow;

import java.util.Scanner;

class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the ages of Amar, Akbar and Anthony: ");
        int amarAge = input.nextInt();
        int akbarAge = input.nextInt();
        int anthonyAge = input.nextInt();
        System.out.print("Enter the heights (in cm) of Amar, Akbar and Anthony: ");
        double amarHeight = input.nextDouble();
        double akbarHeight = input.nextDouble();
        double anthonyHeight = input.nextDouble();
        String youngestFriend = "Amar";
        int smallestAge = amarAge;
        if (akbarAge < smallestAge) {
            youngestFriend = "Akbar";
            smallestAge = akbarAge;
        }
        if (anthonyAge < smallestAge) {
            youngestFriend = "Anthony";
            smallestAge = anthonyAge;
        }
        String tallestFriend = "Amar";
        double largestHeight = amarHeight;
        if (akbarHeight > largestHeight) {
            tallestFriend = "Akbar";
            largestHeight = akbarHeight;
        }
        if (anthonyHeight > largestHeight) {
            tallestFriend = "Anthony";
            largestHeight = anthonyHeight;
        }
        System.out.println("The youngest friend is " + youngestFriend + " with age " + smallestAge);
        System.out.println("The tallest friend is " + tallestFriend + " with height " + largestHeight + " cm");
        input.close();
    }
}
