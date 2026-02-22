package Apana_Java.Arrayes;

public class StockPrice {
    public static int Stock_Price(int num[]){
        int buy = num[0];
        int profit = 0;
        for (int i = 1; i < num.length; i++) {
            if (buy<num[i]) {
                profit = Math.max(num[i]-buy,profit);
                
            }
            else
            buy = num[i];
           
        }
        return profit;

    }
    public static void main(String[] args) {
        int num[]={7,1,5,3,6,4};
       System.out.println( Stock_Price(num));
    }
    
}
