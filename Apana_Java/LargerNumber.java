package Apana_Java;

public class LargerNumber {
    public static void Maxumber(int arr[][]){
        int max= Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j]>max) {
                    max=arr[i][j];
                    
                }
                
            }
            
        } 
        System.out.println("The MAX value in the arry is: "+max);
    }
    public static void Manumber(int arr[][]){
        int min= Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j]<min) {
                    min=arr[i][j];
                    
                }
                
            }
            
        } 
        System.out.println("The MIN value in the arry is: "+min);
    }
    public static void main(String[] args) {
        int arr[][]  = { {1,4,9},{11,4,3},{2,2,3} };
        Maxumber(arr);
        Manumber(arr);
       
       
    }
    
}
