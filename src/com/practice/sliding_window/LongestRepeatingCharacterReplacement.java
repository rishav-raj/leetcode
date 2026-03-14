package com.practice.sliding_window;

public class LongestRepeatingCharacterReplacement {

    public static void main(String[] args) {

    }

    public int characterReplacement(String s, int k) {
        char[] sArray = s.toCharArray();
        int[] charCountMap = new int[26];
        int maxCharCount = 0;
        int i=0;

        for (int j=0 ; j < sArray.length ; ++j) {
            ++charCountMap[sArray[j] - 'A'];
            maxCharCount = Math.max(maxCharCount, charCountMap[sArray[j] - 'A']);
            if ((j-i+1) - maxCharCount > k) {
                --charCountMap[sArray[i++] - 'A'];
            }
        }
        return s.length() - i;
    }

}
