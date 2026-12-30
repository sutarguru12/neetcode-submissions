class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for(int num : prices){
            minPrice = Math.min(num, minPrice);

            if(num > minPrice){
                int currProfit = num - minPrice;
                maxProfit = Math.max(maxProfit, currProfit);
            }
        }
        return maxProfit;
    }
}
