package Apana_Java;

import java.util.Scanner;

public class basic {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter three number : ");
        double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();
        double average = (a+b+c)/3;
        System.out.println("The Average of Three Number is : "+average);
    }
    
}
