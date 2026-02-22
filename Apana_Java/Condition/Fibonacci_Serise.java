package Apana_Java;
import java.util.Scanner;
public class Fibonacci_Serise {
    public static void main(String[] args) {
        int first =0;
        int second = 1;
        int third;
        Scanner  scan = new Scanner(System.in);
        System.out.println("Enter the nth number: ");
        int n= scan.nextInt();
        System.out.print(first+" "+second);
        for (int i = 2; i <=n; i++) {
            third = first + second;
           first=second;
           second = third;
          
           System.out.print(" "+third);

            
        }    }
    
}
