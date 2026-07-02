package com.leetcode.medium.level;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ReverseWords {


        public static String reverseWords(String test) {
            String revStr;
//            String[] strArr = test.trim().split(" ");
            StringBuilder sb = new StringBuilder(test);
            revStr = sb.reverse().toString(); //edistuo gniniar si ti

            return revStr;
        }

        public static void main(String[] args){
            String test = "it is raining outside";
            System.out.println(reverseWords(test));
        }
    }

