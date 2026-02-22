package Apana_Java.Gready;

import java.util.ArrayList;

public class IndianCoin {
    public static void main(String[] args) {
        Integer coins[] ={1,2,5,10,20,50,100,200,500};
        int coinCount=0;
        int amount =590;
        ArrayList<Integer>a = new ArrayList<>();
        for(int i=coins.length-1;i>=0;i--){
            if(coins[i]<=amount){
                while (coins[i]<=amount) {
                    coinCount++;
                    a.add(coins[i]);
                    amount-=coins[i];
                    
                }
            }
        }
        System.out.println("The minimum coins is "+coinCount);
        System.out.println(a);

    }
    
}
