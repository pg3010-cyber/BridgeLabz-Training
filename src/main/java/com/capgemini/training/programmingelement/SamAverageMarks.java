package com.capgemini.training.programmingelement;

public class SamAverageMarks {

    public static void main(String[] args) {
        String name = "Sam";
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int numberOfSubjects = 3;

        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = (double) totalMarks / numberOfSubjects;

        System.out.println(name + "'s average mark in PCM is " + averageMarks);
    }
}