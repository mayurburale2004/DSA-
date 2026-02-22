package Function;

public class Palimdrom {
    public static boolean Palimdrom_Num (int n){
      int  last_digit ;
      int num=0;
      int pow=0;
      int palim = n;

        while (n>0) {
last_digit =n%10;

           num = (num*10)+last_digit;
           n=n/10;
        }
        if (palim ==num) {
            return true;
            
        }
        return false;
       
    }
    public static void main(String[] args) {
        int n =12;
        System.out.println(Palimdrom_Num(n) );
    }
}