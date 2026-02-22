package Function.Facto;

import java.util.Scanner;

public class Average {
    public static int average(int a,int b,int c){
        int avg = (a+b+c)/3;
        return avg;
    }
    public static void main(String[] args) {
        System.out.println("Enter three number");
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        System.out.println("The average of three number is "+average(a,b,c));


    }
    
}
