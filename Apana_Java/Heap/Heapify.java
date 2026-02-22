package Apana_Java.Heap;

import java.util.*;

public class Heapify {
    ArrayList<Integer> tree=  new ArrayList<>();
    void add(int val){
        tree.add(val);
        heapify(tree.size()-1);
    }
    void heapify(int index){
        if(index==0) return;
        int par= (index-1)/2;
        if(tree.get(index)<tree.get(par)){
            Collections.swap(tree ,index ,par);
            heapify(par);
        }
    }


    

    public static void main(String[] args) {
        Heapify hp = new Heapify();
        hp.add(50);
        System.out.println(hp.tree);
        hp.add(60);
        System.out.println(hp.tree);
        hp.add(40);
        System.out.println(hp.tree);
        hp.add(90);
        System.out.println(hp.tree);
        hp.add(70);
        System.out.println(hp.tree);
        hp.add(20);
        System.out.println(hp.tree);

        
    }

    
}
