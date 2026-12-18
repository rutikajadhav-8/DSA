package Arrays;

public class Q21_BestTimeToBuyAndSellStock {
    static int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int maximumProfit = 0;

        for(int i = 0; i< prices.length; i++){
            if(prices[i] < min){
                min = prices[i];
            }

            int profit = prices[i] - min;

            if(maximumProfit < profit){
                maximumProfit = profit;
            }
        }

        return maximumProfit;
    }
    public static void main(String[] args) {
        int [] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
}
