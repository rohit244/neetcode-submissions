class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int buy = 0;
        int sell = 1;
        while(sell<prices.length){
            if(prices[buy]>prices[sell]){
                buy = sell;
            }else{
                int profit = prices[sell] - prices[buy];
                ans = ans>profit ? ans : profit;
            }
            sell++;
        }
        return ans;
    }
}
