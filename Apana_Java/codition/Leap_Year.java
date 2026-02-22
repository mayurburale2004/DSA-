package codition;
import java.util.Scanner;
public class Leap_Year {
   static Scanner scan = new Scanner (System.in);
    /**
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("Enter the year");
        int year = scan.nextInt();
        if (year %2==0) {
            System.out.println("this is Leap Years");
            
        }
        else
        System.out.println("Not a leap years");
        
    }
}
