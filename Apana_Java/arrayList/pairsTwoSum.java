package Apana_Java.arrayList;

import java.util.ArrayList;


public class pairsTwoSum {
public static boolean PairSum(ArrayList<Integer>arr,int target){
    int lp=0,rp=arr.size()-1;
while (lp<rp) {
    int sum=arr.get(lp)+arr.get(rp);
    if (sum==target) {
        return true;
    }
    if (arr.get(lp)+arr.get(rp)<sum) {
        lp++;
    }
    else{
        rp--;
    }
    
}
return false;
}
    public static void main(String[] args) {
         ArrayList<Integer>arr=new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
       int target=51;
     System.out.println(PairSum(arr,target));
    }
    
}
