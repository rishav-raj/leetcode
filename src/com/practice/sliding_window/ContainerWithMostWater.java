package com.practice.sliding_window;

public class ContainerWithMostWater {


    public static void main(String[] args) {

    }

    public int maxArea(int[] height) {
        int i = 0, j = height.length -1;
        int maxArea = 0;
        while (i < j) {
            int area = (j-i) * Math.min(height[i], height[j]);
            maxArea = Math.max(area, maxArea);
            if (height[i] < height[j])
                ++i;
            else
                --j;
        }
        return maxArea;
    }

}
