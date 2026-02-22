package Apana_Java;

import java.util.Scanner;

public class Area_of_Squre {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the side of squre: ");
        float side = scan.nextFloat();
        float area = side*side;
        System.out.println("The Area of Square is :- "+area);
    }
    
}
