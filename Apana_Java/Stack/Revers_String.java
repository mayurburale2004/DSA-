package Apana_Java.Stack;

import java.util.Stack;

public class Revers_String {
    public static String  revers(String str){
        Stack<Character> s= new Stack<>();
        int indx=0;
        while(indx<str.length()){
            s.push(str.charAt(indx));
            indx++;
        }
        StringBuilder re= new StringBuilder("");
        while (!s.isEmpty()) {
            char curr = s.pop();
            re.append(curr);
        }
       
        return re.toString();
    }
    public static void main(String[] args) {
        String str= "May";
        String s =revers(str);
        System.out.println(s);
    }
    
}
