package com.basic.dsa.problems;

public class SlidingWindowSum {


    public static void main(String[] args) {
        printSlidingWindowSum();
    }


    public static void printSlidingWindowSum() {

    int arr[] = {12, 15, 76, 45, 23, 98, 65};

    int windowSum = 0;
    int frameSize = 3;

    for(int i = 0; i<frameSize ; i++){
        windowSum += arr[i];
    }

        System.out.println("Sum of three numbers"+windowSum);

    for(int j = 1; j<=arr.length-frameSize; j++){

        windowSum = windowSum - arr[j - 1] + arr[j + frameSize - 1];
        System.out.println("Sum of new three numbers"+windowSum);
    }

    }


}
