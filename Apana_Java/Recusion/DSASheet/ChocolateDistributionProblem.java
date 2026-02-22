import java.util.Arrays;


public class ChocolateDistributionProblem {
    public  int diff(int []arr,int m){
        Arrays.sort(arr);
        int n=arr.length;
        int mindiff=Integer.MAX_VALUE;
        for (int i = 0; i+m-1 <n ; i++) {
            int di=arr[i+m-1]-arr[i];
            if (di<mindiff) {
                mindiff=di;
                
            }
            
        }
        return mindiff;

    }
    public static void main(String[] args) {
      int arr[] = {7, 3, 2, 4, 9, 12, 56};
      int m= 3 ;
        ChocolateDistributionProblem c =new ChocolateDistributionProblem();
       System.out.println( c.diff(arr, m));
    }
    
}
