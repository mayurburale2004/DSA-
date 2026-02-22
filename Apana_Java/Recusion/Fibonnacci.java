package Apana_Java.Recusion;

public class Fibonnacci {
    public static int fib(int n){
        if (n==1) {
            return 1;
            
        }
        else if (n==0) {
            return 0;
            
        }
       
        int f= fib(n-1)+fib(n-2);
        return f;

    }
    public static void main(String[] args) {
        int n =5;
        System.out.println(fib(n));
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i)+" ");
            
        }
    }
    
}
