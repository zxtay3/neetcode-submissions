class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;

        for (int right = 0; right < prices.length; right++){
            if (prices[right] < minPrice){
                minPrice = prices[right];
                continue;
            }

            int currProfit = prices[right] - minPrice;

            if (currProfit > maxProfit){
                maxProfit = currProfit;
            }

        }
        return maxProfit;
    }
}
