package com.basic.dsa.problems;

public class PrimeNumberClass {

    public static void main(String[] args){

        System.out.println(findPrimeNumber(69));
    }

    private static boolean findPrimeNumber(Integer number){
        boolean isPrime = false;
        if (number > 1){
            for (int i = 2; i<number; i++){
                if(number % i == 0){
                    return isPrime;
                }
            }
            isPrime = true;
        }

        return isPrime;
    }
}
