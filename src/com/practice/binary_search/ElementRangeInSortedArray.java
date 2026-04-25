package com.practice.binary_search;

public class ElementRangeInSortedArray {

    public static void main(String[] args) {

        int[] nums = new int[] {-1,0,3,5,9,12};
        int target = 10;
        System.out.println(searchRange(nums, target));
    }

    public static int[] searchRange(int[] nums, int target) {
        int[] range = new int[] {-1, -1};
        range[0] = findExtreme(nums, target, true);
        range[1] = findExtreme(nums, target, false);
        return range;
    }

    public static int findExtreme(int[] nums, int target, boolean isStart) {
        int result = -1;
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right-left)/2;
            if (target == nums[mid]) {
                result = mid;
                if (isStart) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            else if (target < nums[mid]) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }
        return result;
    }

}
