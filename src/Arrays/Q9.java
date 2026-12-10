package Arrays;

import java.util.HashMap;
import java.util.Map;

public class Q9 {
//    You are given an integer array prices, where prices[i]
//    represents the price of a stock on the ith day.
//
//    Find the maximum profit you can achieve by choosing one
//    day to buy the stock and a different future day to sell it.
    static void main() {

        int[] arr =
//                {7,1,5,3,6,4}
//                {7,6,4,3,1}
//        {1,2,3,4,5}
//        {5,5,5}
        {}
                ;
        System.out.println(maxDiff(arr));

    }
    static int maxDiff(int[] arr){
        if(arr==null ||arr.length<2){
            return 0;
        }
        Map<Integer, Integer> buffer = new HashMap<>();
        int maxProfit = 0;
        int minBuy = 10000;
        int n = arr.length-1;
        for (int i=0; i< arr.length; i++){
            if(arr[i]<minBuy){
                minBuy = arr[i];

            }
            else if(maxProfit<(arr[i]-minBuy)){
                maxProfit=arr[i]-minBuy;
            }
        }
        return maxProfit;
    }
}
