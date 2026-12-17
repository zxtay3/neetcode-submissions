class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int maxProfit = 0;

        for (int right = 0; right < prices.length; right++){
            if (prices[right] < prices[left]){
                left = right;
                continue;
            }

            int currProfit = prices[right] - prices[left];

            if (currProfit > maxProfit){
                maxProfit = currProfit;
            }

        }
        return maxProfit;
    }
}
