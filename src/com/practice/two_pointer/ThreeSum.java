package com.practice.two_pointer;

import java.util.*;

public class ThreeSum {

    public static void main(String[] args) {
//        int[] nums = new int[] {-1,0,1,2,-1,-4};
        int[] nums = new int[] {-2, 0, 1, 1, 2, -1, 1, -2, 0, 4};
//        System.out.println(twoSumTrial(nums));
        System.out.println(threeSum(nums));
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        int targetSum = 0;
        // Sort the array
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; ++i) {
            // If the first element of triplet is > 0 in sorted array, we will never find the right triplet.
            if (nums[i] > targetSum) break;

            // Skip the current element if it was visited previously
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right];
                if (currentSum == targetSum) {
                    triplets.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    // If a triplet is found, advance left and right and squeeze until their duplicates are removed
                    ++left;
                    while (left < right && nums[left-1] == nums[left]) ++left;
                    --right;
                    while (left < right && nums[right+1] == nums[right]) --right;
                } else if (currentSum < targetSum) {
                    ++left;
                    while (left < right && nums[left-1] == nums[left]) ++left;
                } else {
                    --right;
                    while (left < right && nums[right+1] == nums[right]) --right;
                }
            }
        }
        return triplets;
    }

    public static List<List<Integer>> threeSumV1(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; ++i) {
            if (nums[i] > 0)
                break;
            if ((i == 0) || (i - 1 >= 0 && nums[i] != nums[i - 1]))
                result.addAll(twoSumSorted(nums, i, -nums[i]));
        }
        return result;
    }

    public static List<List<Integer>> twoSumSorted(int[] nums, int startIndex, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        for (int left=startIndex+1, right=nums.length-1 ; left < right ; ) {
            if (nums[left] + nums[right] == targetSum) {
                List<Integer> found = new ArrayList<>();
                found.add(nums[startIndex]);
                found.add(nums[left]);
                found.add(nums[right]);
                result.add(found);
                while (nums[left] == nums[left+1] && left < right)
                    ++left;
                ++left;
                while (nums[right-1] == nums[right] && left < right)
                    --right;
                --right;
            } else if (nums[left] + nums[right] < targetSum) {
                while (nums[left] == nums[left+1] && left < right)
                    ++left;
                ++left;
            } else {
                while (nums[right-1] == nums[right] && left < right)
                    --right;
                --right;
            }
        }
        return result;
    }

    public static List<List<Integer>> twoSumV1(int[] nums, int startIndex, int targetSum) {
        Set<Integer> numSet = new HashSet<>();
        List<List<Integer>> result = new ArrayList<>();
        for (int i=startIndex+1 ; i < nums.length ; ++i) {
            if (numSet.contains(targetSum - nums[i])) {
                List<Integer> found = new ArrayList<>();
                found.add(nums[startIndex]);
                found.add(targetSum - nums[i]);
                found.add(nums[i]);
                result.add(found);
            } else {
                numSet.add(nums[i]);
            }
        }
        return result;
    }

}
