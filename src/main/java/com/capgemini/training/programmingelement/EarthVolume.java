package com.capgemini.training.programmingelement;


public class EarthVolume {

    public static void main(String[] args) {
        double radiusInKm = 6378;
        double kmPerMile = 1.6;
        double radiusInMiles = radiusInKm / kmPerMile;

       
        double volumeInCubicKm = (4.0 / 3) * Math.PI * Math.pow(radiusInKm, 3);
        double volumeInCubicMiles = (4.0 / 3) * Math.PI * Math.pow(radiusInMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " + volumeInCubicKm
                + " and cubic miles is " + volumeInCubicMiles);
    }
}