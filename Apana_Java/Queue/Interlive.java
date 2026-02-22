package Apana_Java.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Interlive {
    public static void interLeave(Queue<Integer>q){
        Queue<Integer>First=new LinkedList<>();
        int size=q.size();
        for (int i = 0; i < size/2; i++) {
            First.add(q.remove());
        }
        while (!First.isEmpty()) {
            q.add(First.remove());
            q.add(q.remove());
        }

    }
    public static void main(String[] args) {
        Queue<Integer>q=new LinkedList<>();

       for (int i = 1; i <=10; i++) {
        q.add(i);
       }
       interLeave(q);
       while (!q.isEmpty()) {
        System.out.print(q.remove()+" ");
       }
       System.out.println();
        
    }
    
}
