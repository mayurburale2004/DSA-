package Apana_Java;

public class Transpose_Matrix {
    public static void Transpose(int arr[] []) {
        int row=2,column=3; 
        int[][]transpose=new int[column][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                transpose[j][i]= arr[i][j];
                
            }

                               }
        print_Arr(transpose);
        
    }
    public static void print_Arr(int arr[] []) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
           
        }
        
    }
    public static void main(String[] args) {
        int[][]arr= { {2,3,7}, {5,6,7} };
        print_Arr(arr);
        Transpose(arr);

        
    }
    
}
