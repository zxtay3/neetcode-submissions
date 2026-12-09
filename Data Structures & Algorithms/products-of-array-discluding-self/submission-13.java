class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        int prefixProduct = 1;
        for (int i =0; i < n; i++){
            res[i] = prefixProduct;
            prefixProduct *= nums[i];
        }

        int suffixProduct = 1;
        for (int i = n-1; i >= 0; i--){
            res[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }
        return res;
    }
}  
