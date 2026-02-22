package Apana_Java.Pattern;

public class Hollow_Rectangle {
    public static void hollow_rectangle(int row , int coloum){
        for (int i =1 ; i <= row; i++) {
            for (int j = 1; j <= coloum; j++) {
                if (i==1 || i==row|| j==1 || j== coloum) {
                    System.out.print("*");
                    
                }
                else
                System.out.print(" ");

                
            }
            System.out.println();
            
        }
    }
    public static void main(String[] args) {
        hollow_rectangle(5, 5);
    }
    
}
