package com.leetcode.medium.level;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeating_mv {

    public static int lengthOfLongestSubstring(String s) {

        String newStr = "";
        char[] ary = s.toCharArray();
        int j = 0;

        for(char ch : ary){

            if(!newStr.contains(String.valueOf(ch))){
                newStr += ch;
                j++;
            }else{
                return j;
            }

        }
        return j;
    }

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
    }
}

