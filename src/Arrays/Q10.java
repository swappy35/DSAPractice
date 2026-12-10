package Arrays;

public class Q10 {
//    This is LeetCode 122 — Best Time to Buy and Sell Stock II.

    static void main() {
        int[] prices =
//                {7, 1, 5, 3, 6, 4}
//                {7,6,4,3,1}
//        {1,2,3,4,5}
//        {5,5,5}
        {}
                ;
        System.out.println(cummProfit(prices));
    }

    static int cummProfit(int[] prices){
        if (prices == null || prices.length<2){
            return 0;
        }
        int cummProfit = 0;
        for(int i=1; i<prices.length; i++){
            if(prices[i-1]<prices[i]){
                cummProfit += prices[i]-prices[i-1];
            }
        }
        return cummProfit;
    }
}
