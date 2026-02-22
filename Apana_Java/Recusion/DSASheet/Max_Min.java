package Apana_Java.Recusion.DSASheet;
public class Max_Min {
    public static int Max_Number(int arr[]){
        int Max=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>Max) {
            Max=arr[i];
            }
        }
        return Max;
    }
    public static int Min_number(int arr[]){
        int Min =Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]<Min) {
                Min=arr[i];
            }
        }
        return Min;
    }
    public static void main(String[] args) {
        int arr[]={2,6,4,8,9,10};
        System.out.println(Max_Number(arr));
        System.out.println(Min_number(arr));
    
    }
    
}
