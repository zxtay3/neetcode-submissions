class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalProduct = 1;
        int zeroCount = 0;
        for (int num : nums){
            if (num != 0){
                totalProduct *= num;
            }else {
                zeroCount += 1;
            }
        }
        if (zeroCount >= 2){
            return new int[nums.length];
        }
        for (int i =0 ; i < nums.length; i++){
            if (zeroCount == 0){
                nums[i] = totalProduct / nums[i];
                continue;
            }
            if(nums[i] == 0){
                nums[i] = totalProduct;
            }else{
                nums[i] = 0;
            }
        }
        return nums;
    }
}  
