package Apana_Java.Queue;

import java.util.LinkedList;
import java.util.*;

public class reversOfHafe {
    public static void hRevers( Queue<Integer>q,int k){
        int size = q.size()-k;
       Stack<Integer>s= new Stack<>();
     //  Queue<Integer>q1=  new LinkedList<>();
        for (int i = 0; i < k; i++) {
        s.add(q.remove());
  
        }
        while (!s.isEmpty()) {
            q.add(s.pop());
        }
        for (int i = 0; i <size ; i++) {
          q.add(q.remove());
        }
    
    }
    public static void main(String[] args) {
        Queue<Integer>q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.add(70);
        q.add(80);
        q.add(90);
        q.add(100);
        int k=5;
        hRevers(q,k);
        System.out.println(q);
        
    }
    
}
//Q = [10, 20, 30, 40, 50, 60, 70,80, 90, 100] ,k=5Sample Output 1: Q = [50, 40, 30, 20, 10, 60, 70,80, 90, 100]