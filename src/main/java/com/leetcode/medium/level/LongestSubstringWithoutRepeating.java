package com.leetcode.medium.level;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeating {

    public static int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;      // start of window
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            // If character already exists and is inside current window
            if (map.containsKey(current) && map.get(current) >= left) {
                left = map.get(current) + 1;
            }

            map.put(current, right);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("abcabcdbb")); // 3
//        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
//        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
    }
}

