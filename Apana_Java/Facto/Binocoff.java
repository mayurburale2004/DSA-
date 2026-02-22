package Function.Facto;


public  class Binocoff {
    public static int  factorial(int n ){
            int f =1;
            for (int i = 1; i<=n; i++) {
             
                f =f*i;
                
            }
            return f;       
        }
        public static int  binoCoffe(int n , int r){
            int n_fact= factorial(n);
            int r_fact= factorial(r);
            int bino_fact= factorial(n-r);
            int bino = n_fact/(r_fact*bino_fact);
            return bino;
        }
    
        public static void main(String[] args) {
          // int fac= factorial(2);
      int re=  binoCoffe(5, 2);
      System.out.println(re);

    }
    
}
