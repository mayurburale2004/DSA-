package Apana_Java;

import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class User_Bill {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Ente the cost price of pencil,pen and eraser:-");
        float pencil = scan.nextFloat();
        float pen = scan.nextFloat();
        float eraser = scan.nextFloat();
        float total = (pen+pencil+eraser);
        System.out.println("The Total bill is :-  "+total);
        float gst = total+(0.18f*total);
        System.out.println("The bill with GST include is:-- "+gst);

    }
    
}
