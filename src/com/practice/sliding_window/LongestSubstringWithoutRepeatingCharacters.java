package com.practice.sliding_window;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        Map<Character, Integer> indexMap = new HashMap<>();
        for (int i=0, j=0 ; j<s.length() ; ++j) {
            char currentChar = s.charAt(j);
            if (indexMap.containsKey(currentChar))
                i = indexMap.get(currentChar) + 1;
            indexMap.put(currentChar, j);
            maxLength = Math.max(maxLength, j-i+1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String emptyInput = "";
        String sizeOneString = "a";
        String allUnique = "abcdef";
        String allDuplicates = "aaaaaa";
        String test = "bbbc";
        System.out.println(emptyInput + " : " + lengthOfLongestSubstring(emptyInput));
        System.out.println(sizeOneString + " : " + lengthOfLongestSubstring(sizeOneString));
        System.out.println(allUnique + " : " + lengthOfLongestSubstring(allUnique));
        System.out.println(allDuplicates + " : " + lengthOfLongestSubstring(allDuplicates));
        System.out.println(test + " : " + lengthOfLongestSubstring(test));
    }

}
