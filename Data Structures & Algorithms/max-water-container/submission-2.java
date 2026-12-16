class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int left = 0;
        int right = heights.length - 1;

        while (left < right){
            int leftHeight = heights[left];
            int rightHeight = heights[right];
            int currArea = (right - left) * Math.min(leftHeight, rightHeight);
            if (currArea > maxArea){
                maxArea = currArea;
            }
            if (heights[left] < heights[right]){
                left++;
            } else if (heights[left] > heights[right]){
                right--;
            } else {
                left++;
            }
        }
        return maxArea;
    }
}
