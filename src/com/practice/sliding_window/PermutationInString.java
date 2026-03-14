package com.practice.sliding_window;

import java.util.Arrays;

public class PermutationInString {

    public static void main(String[] args) {

    }

    public static boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;

        int[] charCountMapS1 = new int[26];
        Arrays.fill(charCountMapS1, 0);
        int[] charCountMapS2 = new int[26];
        Arrays.fill(charCountMapS2, 0);
        for (int i=0 ; i < s1.length() ; ++i) {
            ++charCountMapS1[s1.charAt(i) - 'a'];
            ++charCountMapS2[s2.charAt(i) - 'a'];
        }

        if (isPermutationFound(charCountMapS1, charCountMapS2))
            return true;
        else {
            for (int i=s1.length(); i < s2.length() ; ++i) {
                ++charCountMapS2[s2.charAt(i) - 'a'];
                --charCountMapS2[s2.charAt(i - s1.length()) - 'a'];
                if (isPermutationFound(charCountMapS1, charCountMapS2))
                    return true;
            }
        }
        return false;
    }

    private static boolean isPermutationFound(int[] charCountMapS1, int[] charCountMapS2) {
        for (int i=0 ; i < 26 ; ++i)
            if (charCountMapS1[i] != charCountMapS2[i])
                return false;
        return true;
    }

    public static boolean checkInclusionV1(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;

        for (int i=0 ; i < (s2.length() - s1.length() + 1) ; ++i) {
            if (isAnagramV1(s1, s2.substring(i, i + s1.length()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAnagramV1(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] charCountMap = new int[26];
        Arrays.fill(charCountMap, 0);

        for (int i=0 ; i < s.length() ; ++i) {
            char currentChar = s.charAt(i);
            ++charCountMap[currentChar - 'a'];
        }

        for (int i=0 ; i < t.length() ; ++i) {
            char currentChar = t.charAt(i);
            --charCountMap[currentChar - 'a'];
            if (charCountMap[currentChar - 'a'] < 0)
                return false;
        }

        return true;
    }

}
