package com.fox;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    //Two-method pattern (effectively DFS with memorization). Leetcode medium / pathfinding
    public List<int[]> findPath(boolean[][] maze){
        if(maze == null || maze.length == 0){ return null; }

        List<int[]> route = new ArrayList<>();

        //Recursive backtracking
        //Reverse Path finding (from bottom right corner)
        if(findPath(maze, maze.length - 1, maze[0].length - 1, route)){
            return route;
        }
        return null;
    }

    private boolean findPath(boolean[][] maze, int r, int c, List<int[]> route){
        //Base case validation
        if(c < 0 || r < 0 || !maze[r][c]){
            return false;
        }

        //Origin / Starting point detection
        boolean isAtOrigin = (r == 0) && (c == 0);

        //Stops immediately if at origin (success!)
        if(isAtOrigin || findPath(maze, r - 1, c, route) || findPath(maze, r, c -1, route)){
            route.add(new int[]{r, c});
            return true;
        }
        return false;
    }
}
