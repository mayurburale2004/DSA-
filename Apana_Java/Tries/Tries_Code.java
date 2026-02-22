package Apana_Java.Tries;
import java.util.*;
public class Tries_Code {
    static class Node {
        Node childran[]= new Node [26];
        boolean end = false;
        Node(){
            for (int i = 0; i < 26; i++) {
                childran[i]=null;
                              
            }
        }

    }
    public static Node root= new Node();
    public static void inseart(String word){
        Node curr=root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i)-'a';
            if (curr.childran[idx]==null) {
                curr.childran[idx]= new Node();
                
            }
            curr= curr.childran[idx];
            
        }
        curr.end = true;
    }
    public static boolean search(String key){
        Node curr= root;
        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i)-'a';
            if (curr.childran[idx]==null) {
                return false;
                
            }
            curr=curr.childran[idx];

            
        }
        return curr.end==true;
    }
    public static void main(String[] args) {
        String word[]={"the","a","there","their","any","thee"};
        for (int i = 0; i < word.length; i++) {
            inseart(word[i]);
            
        }
        System.out.println(search("thekj"));
        
    }
    
}
