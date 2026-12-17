class Solution {
    public int trap(int[] height) {
        int waterCollected = 0;
        int left = 0;
        int right = height.length - 1;
        int leftHeight = 0;
        int rightHeight = 0;

        while (left < right){
            leftHeight = Math.max(leftHeight, height[left]);
            rightHeight = Math.max(rightHeight, height[right]);

            if (leftHeight < rightHeight){
                waterCollected += leftHeight - height[left];
                left++;
            } else {
                waterCollected += rightHeight - height[right];
                right--;
            }
        }
        return waterCollected;
    }
}
