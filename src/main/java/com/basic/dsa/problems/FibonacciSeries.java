package com.basic.dsa.problems;

import java.util.ArrayList;
import java.util.List;

public class FibonacciSeries {

    public static void main(String[] args){

        System.out.println(printFibonacci(30));
        System.out.println(printFibonacci(30).size());

    }

    private static List printFibonacci(Integer n){

        ArrayList<Integer> fabinacciSeries = new ArrayList<Integer>();

        // add previous 2 numbers and store into list

        for (int i =0; i<n; i++){
            if (fabinacciSeries.size()<2){
                fabinacciSeries.add(i);
            } else {
                fabinacciSeries.add(fabinacciSeries.get(i-2) + fabinacciSeries.get(i-1) );
            }
        }

        return fabinacciSeries;
    }
}
