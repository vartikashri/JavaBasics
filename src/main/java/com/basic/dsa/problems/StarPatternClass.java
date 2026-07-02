package com.basic.dsa.problems;

public class StarPatternClass {

    public static void main(String[] args){
        printStars(4);
    }

 /*   private static void printStars(int numberOfRows){

        for(int i = 1; i<=numberOfRows;i++){
            for(int j = 1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/

    private static void printStars(int numberOfRows){

        for(int i = 1; i<=numberOfRows;i++){

            for(int j = numberOfRows - i ; j>0;j--){
                System.out.print(" ");
            }

            for(int j = 1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
