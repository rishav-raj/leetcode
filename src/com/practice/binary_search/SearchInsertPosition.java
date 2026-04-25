package com.practice.binary_search;

public class SearchInsertPosition {

    public static void main(String[] args) {

        int[] nums = new int[] {-1,0,3,5,9,12};
        int target = 10;
        System.out.println(searchInsert(nums, target));
    }

    public static int searchInsert(int[] nums, int target) {
        int result = -1;
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right-left)/2;
            if (target == nums[mid]) {
                result = mid;
                break;
            } else if (target < nums[mid]) {
                right = mid - 1;
                result = mid;
            } else {
                left = mid + 1;
                result = mid + 1;
            }
        }
        return result;
    }

    public static int searchInsertV2(int[] nums, int target) {
        int result = -1;
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right-left)/2;
            if (target == nums[mid]) {
                return mid;
            } else if (target < nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

}
