package Apana_Java.arrayList;

import java.util.*;

public class StoreWater {
    public static int maxContains(ArrayList<Integer>arr){
        int max=0;
        int lp=0,rp=arr.size()-1;
   while (lp<rp) {
  
    int height =Math.min(arr.get(lp), arr.get(rp));
    int width = rp-lp;
    int total_Water=width*height;
    max=Math.max(max, total_Water);
    if (arr.get(lp)<arr.get(rp)) {
        lp++;
    }
    else{
        rp--;
    }
   }
        return max;
    }
    public static void main(String[] args) {
         ArrayList<Integer>arr=new ArrayList<>();
        arr.add(1);
        arr.add(8);
        arr.add(6);
        arr.add(2);
        arr.add(5);
        arr.add(4);
        arr.add(8);
        arr.add(3);
        arr.add(7);
        System.out.println(maxContains(arr));
    }
    
}
