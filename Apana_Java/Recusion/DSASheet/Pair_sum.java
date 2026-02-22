package Apana_Java.Recusion.DSASheet;

public class Pair_sum {
    public static boolean pairSum(int arr[],int target){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i]+arr[j]==target) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
     int    arr[] = {11, 15, 6, 8, 9, 10},  target = 25;
    System.out.println( pairSum(arr, target));
    
    }
    
}
