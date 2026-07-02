package com.basic.dsa.problems;

import java.util.ArrayList;
import java.util.List;

public class ReverseNumber {

    public static void main(String[] args){
        System.out.println(printReverseNumber(1234567890));
    }

   /* private static String printReverseNumber(int n){
        StringBuilder reverseNumber = new StringBuilder();

        String strNumber = String.valueOf(n);

        char [] strArry = strNumber.toCharArray();
        
        for(int i = strArry.length - 1; i>=0; i--){
            reverseNumber.append(strArry[i]);
        }

        return reverseNumber.toString();
    }*/

    // More efficient way of revering a number
    private static Integer printReverseNumber(Integer n){
        Integer reverseInteger = 0;

        while ( n>0){
          int lastNumber = n % 10;
          reverseInteger = reverseInteger * 10 + lastNumber;
          n = n /10;
        }

        return reverseInteger;
    }
}
