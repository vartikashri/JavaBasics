package com.basic.dsa.problems;

public class Palindrome {

    public static void main(String[] args){

        System.out.println(printPalindrome(9876789));
    }

    private static Boolean printPalindrome(Integer number){
        Integer originalNumber = number;
        Integer reverseNumber = 0;
        while(number > 0){

            int lastNumber = number % 10;
            reverseNumber = 10 * reverseNumber + lastNumber;
            number = number /10;

        }

        System.out.println( reverseNumber);

        if (originalNumber.equals(reverseNumber))
            return Boolean.TRUE;
        else
            return Boolean.FALSE;
    }
}
