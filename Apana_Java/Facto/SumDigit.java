package Function.Facto;

public class SumDigit {
    public static int Sum_Digit(int n){
      int   sum= 0;
       int last_digit;
        while (n>0) {
            last_digit = n%10;
            sum = sum + last_digit;
            n = n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int n = 11250;
        System.out.println(Sum_Digit(n));
    }
    
}
