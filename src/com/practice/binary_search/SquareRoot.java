package com.practice.binary_search;

public class SquareRoot {

    public int mySqrt(int x) {
//        int[] nums = new int[x+1];
        long left = 0;
        long right = x+1;
        long root = 0;

        while (left <= right) {
            long mid = left + (right - left) / 2;
//            if (x / mid < mid) {
            if (x < mid*mid) {
                right = mid - 1;
//            } else if (x / mid == mid) {
            } else if (x == mid*mid) {
                root = mid;
//                return mid;
//                left = mid + 1;
            } else {
                left = mid + 1;
                root = mid; // which is the final value of right in the end
            }
        }
        return (int) root;
//        return (int) right;
    }

    public int mySqrtV2(int x) {
        if (x < 2) return x;

        int left = 2;
        int right = x/2;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (x / mid >= mid) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return right;
    }

}
