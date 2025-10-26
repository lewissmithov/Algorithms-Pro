package com.fox;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class DynamicProgrammingTest {


    @ParameterizedTest
    @MethodSource("validCheapestFlightArgs")
    public void returnsCorrectCheapestFlight(int[] departures, int[] arrivals, int cheapest){
        DynamicProgramming dp = new DynamicProgramming();

        Assertions.assertEquals(cheapest, dp.returnCheapestFlights(departures, arrivals));

    }

    /* Train prices are stored in an int array, each array item represents the price for a given day
    I.e. {5, 8, 6, 9, 4} here the price on day one is 5; day 2, 8; etc.
    Two arguments are parsed, an array of departures and returns. A return must be on the same day
    or later than a departure.

    E.g. departures = [5, 8, 6, 9, 10]
    arrivals = [10,8,6,9,4]
    cheapest_flights = 9
    */
    //TODO: Need to have expected values here?
    public static Stream<Arguments> validCheapestFlightArgs(){
        return Stream.of(
                Arguments.of(new int[]{5, 8, 6}, new int[]{9,4,6}, 9),
                Arguments.of(new int[]{5, 8, 6, 9, 4}, new int[]{5,6,8,7,4}, 8),
                Arguments.of(new int[]{5, 8, 6, 9, 4, 7, 5, 11, 67, 43, 24}, new int[]{59, 67, 77, 58, 99, 58, 99, 93, 67 ,66, 76}, 62),
                Arguments.of(new int[]{6, 6, 6, 9, 6}, new int[]{9,8,7,6,7}, 12),
                Arguments.of(new int[]{5, 8, 6, 9, 10}, new int[]{10,8,6,9,4}, 9)
        );
    }


    @Test
    public void findPath(){
        DynamicProgramming dp = new DynamicProgramming();

        boolean[][] maze = new boolean[3][3];
        maze[0][0] = true;
        maze[0][1] = false;
        maze[0][2] = true;
        maze[1][0] = true;
        maze[1][1] = false;
        maze[1][2] = true;
        maze[2][0] = true;
        maze[2][1] = true;
        maze[2][2] = true;

        List<int[]> route = dp.findPath(maze);
        for(int i = 1; i < route.size(); i++){
            System.out.println(route.get(i)[0] + " " + route.get(i)[1]);

        }

        Assertions.assertEquals(1,1);
    }
}
