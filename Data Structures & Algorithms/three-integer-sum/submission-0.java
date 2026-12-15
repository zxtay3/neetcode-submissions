class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        int len = nums.length;

        for (int i = 0; i < len - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = len - 1;
            int target = -nums[i];

            while (left < right) {
                if(nums[left] + nums[right] < target){
                    left ++;
                } else if(nums[left] + nums[right] > target){
                    right--;
                } else {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left -1]){
                        left++;
                    }
                } 
            }
        
        }
        return res;
    }
}
