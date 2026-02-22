package Apana_Java.Arrayes;

public class SubArray {
    public static void main(String[] args) {
        int Numbers []={1,2,3,4,5};
         
        int First=0;  ; int last = Numbers.length-1 ;
       
       while (First<last) {
       int  temp= Numbers[last];
        Numbers[last]= Numbers[First];
        Numbers[First]= temp;
        First++;
        last--;
   
       }
        
           for (int i = 0; i < Numbers.length; i++) {
            System.out.println(Numbers[i]);
            
           }
            
            
        }
    }
    

