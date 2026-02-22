package Apana_Java.Recusion.DSASheet;

public class ReversArray {
    public static void Reves_Array(int arr[]){
    int n =arr.length;
    int temp[]=new int[n];
    for (int i = 0; i < n; i++) {
        temp[i]=arr[n-i-1];
        
    }
    for (int i = 0; i < n; i++) {
        arr[i]=temp[i];
    }
        }
    
    public static void main(String[] args) {
        int arr[]={2,3,4,5,6};
        Reves_Array(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" "+arr[i]);
            
        }
    }
    
}
