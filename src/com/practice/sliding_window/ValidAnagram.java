package com.practice.sliding_window;

import java.util.Arrays;

/**
 * Problem Statement : <a href="https://leetcode.com/problems/permutation-in-string/description/">Valid Anagram</a>
 */
public class ValidAnagram {

    public static void main(String[] args) {
        System.out.println();
    }


    public boolean isAnagram(String s, String t) {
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
