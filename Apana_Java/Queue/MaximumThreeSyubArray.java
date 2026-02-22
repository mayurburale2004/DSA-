package Apana_Java.Queue;

public class MaximumThreeSyubArray {
    public static void subMAx(int arr[],int N,int k){
  int maxA=0;
        for (int i = 0; i < N-k; i++) {
            for (int j = i; j < i+k; j++) {
               maxA=Math.max(maxA, arr[j]);
               
                }
                System.out.print(maxA+" ");
                
            }
          
            
            
        }
        


    
    public static void main(String[] args) {
        int arr[] ={1, 2, 3, 1, 4 ,5 ,2 ,3, 6};
       int N=9, K=3 ;
      subMAx(arr, N, K);
    }
    
}
