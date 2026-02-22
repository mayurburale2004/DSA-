package Function;

public class Even {
    public static boolean isEven (int n){
        if(n%2==0){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int n =4;
        System.out.println("The number " +n+ " is "+isEven(n) );
    }
}
