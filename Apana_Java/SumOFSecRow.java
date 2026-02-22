package Apana_Java;

public class SumOFSecRow {
    public static void Row_Sum(int arr[][]){
        int sum= 0;
        for (int i = 0; i <arr[0].length ; i++) {
            sum+=arr[1][i];
            
        }
        System.out.println("The sum of 2nd row is : "+sum);
    }
    public static void main(String[] args) {
      int arr[][]  = { {1,4,9},{11,4,3},{2,2,3} };

    Row_Sum(arr);
    }
    
}
