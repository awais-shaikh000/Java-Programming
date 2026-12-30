package DSA_1;

// Maximum profit (LEETCODE 121)

public class Arrays_35 {

    public static int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int maxProfit =0 ;
        for(int i=0 ; i<prices.length ; i++){
            
            if(prices[i]<min){
                min = prices[i];
            }else if(prices[i] - min > maxProfit){
                maxProfit = prices[i] - min;
            }            
        }
        return maxProfit;          
    }
    
    public static void main(String[] args){

        int[] prices = {2,4,1};
        int profit = maxProfit(prices);

            System.out.println("Profit is : " + profit);
    }
}
