package com.basic.dsa.problems;

public class SlidingWindowMaxSum {


    public static void main(String[] args) {
        printSlidingWindowSum();
    }


    public static void printSlidingWindowSum() {

    int arr[] = {12, 15, 76, 45, 23, 98, 65};

    int windowSum = 0;
    int frameSize = 3;
    int max;

    for(int i = 0; i<frameSize ; i++){
        windowSum += arr[i];
    }

    max = windowSum;

    for(int j = 1; j<=arr.length-frameSize; j++){

        windowSum = windowSum - arr[j - 1] + arr[j + frameSize - 1];

        if(windowSum > max){
            max  = windowSum;
        }
    }

    System.out.println(" Print the Max : "+max);
        
    }


}
