package Apana_Java.Recusion;

public class Occurance {
public static int Occuen(int arr[],int key,int i){
    if (i==arr.length) {
        return -1;
    }
    if (arr[i]==key) {
        
        System.out.println(" "+i);
        return i;
    }
    return Occuen(arr, key, i+1);
}
    public static void main(String[] args) {
        int arr[]={3,2,4,5,6,2,7,2,2};
        int key=2;
       Occuen(arr, key, 0);
        
    }
    
}
