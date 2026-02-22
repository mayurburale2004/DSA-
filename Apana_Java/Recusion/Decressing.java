package Apana_Java.Recusion;

public class Decressing {
    static void  decNumber(int n){
        if (n==1) {
            System.out.println(n);
            return;
        }
        System.out.println(n+" ");
        decNumber(n-1);


    }
    public static void main(String[] args) {
        decNumber(10);
        
    }
    
}
