package com.fox;

import java.util.Arrays;

public class DynamicProgramming {

    // {5, 8, 6}
    // {9, 4, 6}
    // [,,]
    public int returnCheapestFlights(int[] departures, int[] arrivals) {

        if(departures == null || arrivals == null ||departures.length == 0){
            return 0;
        }

        if (departures.length != arrivals.length){
            throw new IllegalArgumentException("departures and arrivals must have same length");
        }

        int n = arrivals.length; //2



        // Base case
        if(n == 1){
            return departures[0] + arrivals[0];
        }


        int minCost = departures[0] + arrivals[0];
        int minDeparture = departures[0];

        for (int i = 1; i < n; i++) {
            //Option 1: Dest departure with return today:
            int costWithReturnToday = minDeparture + arrivals[i];

            //OPtion 2: Depart and return on the same dat
            int sameDayCost = departures[i] + arrivals[i];

            //Update min cost
            minCost = Math.min(minCost, Math.min(sameDayCost, costWithReturnToday));

            //Update minimum departure for furture days
            minDeparture = Math.min(minDeparture, departures[i]);
        }

        return minCost;

    }
}
