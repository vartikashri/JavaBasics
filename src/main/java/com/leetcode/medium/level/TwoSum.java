package com.leetcode.medium.level;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {

        // Map to store number → index
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            // Check if complement already exists
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            // Store current number and its index
            map.put(nums[i], i);
        }

        // Since problem guarantees one solution,
        // this line theoretically won't execute
        return new int[] {};
    }

    public static void main(String[] args) {

        System.out.println(Arrays.toString(
                twoSum(new int[]{2,7,11,15}, 22)));   // [1,3]

        /*System.out.println(Arrays.toString(
                twoSum(new int[]{3,2,4}, 6)));       // [1,2]

        System.out.println(Arrays.toString(
                twoSum(new int[]{3,3}, 6)));       */  // [0,1]
    }
}

