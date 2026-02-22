package Apana_Java.Sorring;

public class Bubble_Sort {
    public static void bubble_Sort(int arr[]){
        int n =arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j <n-1-i; j++) {
                if (arr[j]>arr[j+1]) {
                    // swap
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                    
                }
                
            }
            
        }

    }
    public static void PrintArry(int arr[]){
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
            
        }
        System.out.print("]");
    }
    public static void main(String[] args) {
        int arr[]= {5,4,8,54,};
        bubble_Sort(arr);
        PrintArry(arr);
    }
    
}
