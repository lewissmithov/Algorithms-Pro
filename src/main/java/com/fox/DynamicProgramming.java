package com.fox;

import java.util.Arrays;

public class DynamicProgramming {

    // {5, 8, 6}
    // {9, 4, 6}
    // 9   12 12
    public int returnCheapestFlights(int[] departures, int[] arrivals) {

        if(departures == null || arrivals == null ||departures.length == 0){
            return 0;
        }

        if (departures.length != arrivals.length){
            throw new IllegalArgumentException("departures and arrivals must have same length");
        }

        int n = arrivals.length;

        // Base case
        //int[] cheapest = new int[n];
        if(n == 1){
            return departures[0] + arrivals[0];
        }

        //TODO: Still O(n2) time and space... can we get this down
        else{
            int minCost = Integer.MAX_VALUE; //11
            for(int i = 0; i < n; i++){ // 0, 1, 2
                int costForCombination = departures[i] + arrivals[n-1]; //11
                if (costForCombination < minCost)
                    minCost = costForCombination;
            }
            return Math.min(returnCheapestFlights(Arrays.copyOfRange(departures,0, n-1),
                    Arrays.copyOfRange(arrivals,0,n-1)), minCost); // x, 11
        }

    }
}
