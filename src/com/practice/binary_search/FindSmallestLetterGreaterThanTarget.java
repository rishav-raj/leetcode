package com.practice.binary_search;

public class FindSmallestLetterGreaterThanTarget {

    public char nextGreatestLetter(char[] letters, char target) {
        int left = 0;
        int right = letters.length - 1;
        int foundIndex = 0;
        while (left <= right) {
            int mid = left + (right-left) / 2;
            if (target >= letters[mid]) {
                left = mid + 1;
            } else {
                foundIndex = mid;
                right = mid - 1;
            }
        }
        return letters[foundIndex];
    }

    public char nextGreatestLetterV2(char[] letters, char target) {
        int left = 0;
        int right = letters.length - 1;
        while (left <= right) {
            int mid = left + (right-left) / 2;
            if (target >= letters[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return letters[left % letters.length];
    }

}
