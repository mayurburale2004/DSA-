package Apana_Java;

public class liner_Search {
    public static void Linear_Search(int arr[][],int key) {
        for (int i = 0; i < arr[0].length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i][j]==key) {
                    System.out.println("The key found at the index is: "+i +","+j);
                    
                }
                
            }
            
            
        }
        
        
                
        
        
        
    }
    public static void main(String[] args) {
        int arr[] []={{1,2,3},{4,5,6},{7,8,9}};
        int key=8;
        Linear_Search(arr, key);

        
    }
    
}
