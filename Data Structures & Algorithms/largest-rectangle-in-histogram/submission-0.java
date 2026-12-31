class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] rightWall = new int[n];
        Arrays.fill(rightWall, n);
        int[] leftWall = new int[n];
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < n; i++){
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]){
                int prevIdx = stack.pop();
                rightWall[prevIdx] = i;
                leftWall[prevIdx] = stack.isEmpty() ? -1 : stack.peek();   
            }
            stack.push(i);
        }
        
        while (!stack.isEmpty()){
            int prevIdx = stack.pop();
            leftWall[prevIdx] = stack.isEmpty() ? -1 : stack.peek();
        }

        int maxArea = 0;
        for (int i = 0; i < n; i++){
            int width = rightWall[i] - leftWall[i] - 1;
            int currArea = width * heights[i];
            maxArea = Math.max(maxArea, currArea);
        }

        return maxArea;
    }
}
