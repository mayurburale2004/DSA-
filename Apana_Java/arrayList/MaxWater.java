package Apana_Java.arrayList;
import java.util.*;
public class MaxWater {
    public static int maxContains(ArrayList<Integer>arr){
        int max=0;
        for (int i = 0; i < arr.size(); i++) {
            for (int j = i+1; j < arr.size(); j++) {
                int height =Math.min(arr.get(i), arr.get(j));
                int width = j-i;
                int total_Water=width*height;
                max=Math.max(max, total_Water);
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
