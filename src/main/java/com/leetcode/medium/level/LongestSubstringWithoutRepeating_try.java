package com.leetcode.medium.level;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeating_try {


    // findout the length of max nonrepeated substring
    public static int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> map = new HashMap<>();

        int leftPointer = 0;
        int rightPointer = 0;
        int maxSize = 0;
        String subStr = new String();

        while(rightPointer < s.length()){

            char character= s.charAt(rightPointer);

            if(map.containsKey(character)){
                int lastIndex = map.get(character);
                leftPointer = lastIndex + 1;
                subStr = "";
            }

            map.put(character,rightPointer);

            int currentWindowSize = rightPointer - leftPointer + 1;

            if(currentWindowSize > maxSize){
                maxSize = currentWindowSize;
            }

            rightPointer++;
        }

        System.out.println(" max subString : "+subStr);

        return maxSize;

    }

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("abcabkjlasdcdbb")); // 3
//        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
//        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
    }
}

