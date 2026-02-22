package Apana_Java;
import java.util.*;
public class Amnstrong_Number {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int n = scan.nextInt();
        int N = n;
        int Digit;
        int sum = 0;
        while (n!=0) {
         Digit = n%10;
         n = n/10;
           sum +=Digit*Digit*Digit;

           
            
        }
        if (sum==N) {
            System.out.println("This is Amstrong number");
            
        }
        else
        System.out.println("Not Amstrong Number");

    }
}
