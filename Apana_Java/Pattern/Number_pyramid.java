 package Apana_Java.Pattern;

 public class Number_pyramid {
    public static void num_pyramid(int n){
        for (int i = 1; i <=5; i++) {
            for (int j = 1; j <= n-i+1; j++) {
                System.out.print(j);
                
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        num_pyramid(5);
    }

    
}