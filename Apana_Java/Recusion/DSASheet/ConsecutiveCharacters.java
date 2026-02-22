package Apana_Java.Recusion.DSASheet;

public class ConsecutiveCharacters {
    public static void CharctorCons(String str){
        if (str==null || str.length()==0) {
            System.out.println(" ");
            return;
            
        }

        String ans="";
        for (int i = 0; i < str.length()-1; i++) {
            if (str.charAt(i)!=str.charAt(i+1)) {
                ans+=str.charAt(i);
            }
            
               
            
           
        }
        ans+=str.charAt(str.length()-1);
        System.out.println(ans);

    }
    public static void main(String[] args) {
        String str= "aabbcmcaa";
        CharctorCons(str);
    }
    
}
