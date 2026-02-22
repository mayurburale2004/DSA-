package Apana_Java.Graph;

import java.util.*;

public class BFSOfGraph {
    
    static class Edge{
        int ser;
        int dest;
        int wt;
        public Edge(int s,int d, int w){
            this.ser=s;
            this.dest=d;
            this.wt=w;
        }
    }
    public static void BFS( ArrayList<Edge>graph[]){
        Queue<Integer> q = new LinkedList<>();
        boolean vist[]= new boolean[graph.length];
        q.add(0);
        while (!q.isEmpty()) {
            int curr=q.remove();
            if(!vist[curr]){
                System.out.print(curr+" ");
                vist[curr]=true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                    
                }
            }
            
        }
    
    }
    public static void DFS(ArrayList<Edge>graph[],int curr , boolean vist[]){
        System.out.print(curr+" ");
        vist[curr]=true;
        for(int i=0; i<graph[curr].size();i++){
            Edge  e = graph[curr].get(i);
            if (!vist[e.dest]) {
                DFS(graph, e.dest, vist);
                
            }
        }
    }
    public static void main(String[] args) {
        int v=5;
        ArrayList<Edge>graph[] = new ArrayList[v];
        for (int i = 0; i <v; i++) {
            graph[i]= new ArrayList<>();
            
        }
         // vertix 0
        graph[0].add(new Edge(0, 1, 5));
          // vertix 1
        graph[1].add(new Edge(1, 0, 5));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));
        // vertix 2
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 2));
        // vertix 3
        graph[3].add(new Edge(3, 1, 3));
        graph[3].add(new Edge(3, 2, 1));
     // vertix 4
        graph[4].add(new Edge(4, 2, 2));
       // BFS(graph);
       DFS(graph, 0,new boolean [v]);

    }
    
}
