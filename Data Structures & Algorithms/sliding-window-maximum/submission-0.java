class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> MaxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        int[] res = new int[nums.length - k + 1];
        int left = 0;

        for(int right = 0; right < nums.length; right++){
            MaxHeap.offer(new int[]{nums[right], right});

            if (right < k - 1){
                continue;
            }

            while(MaxHeap.peek()[1] < left){
                MaxHeap.poll();
            }

            int topValue = MaxHeap.peek()[0];
            res[left] = topValue;
            left++;
        }
        return res;
    }
}
