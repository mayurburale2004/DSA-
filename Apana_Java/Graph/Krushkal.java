package Apana_Java.Graph;
import java.util.*;

public class Krushkal {
    static class Edge implements Comparable<Edge>{
        int src;
        int dest;
        int wt;
        public Edge(int s, int d , int w){
            this.src=s;
            this.dest=d;
            this.wt=w;

        } 
      
        @Override  
            public int compareTo(Edge e2){
                return this.wt-e2.wt;
            }
        }
    
    static int n =4;
    static int par[] = new int [n];
    static int rank[]=  new int[n];
    public static void inti(){
        for (int i = 0; i <n; i++) {
            par[i]=i;
            
        }
    }
    public static int find(int x){
        if(x==par[x]){
            return x;
        }
        return par[x]=find(par[x]);
    }
    public static void union(int a ,int b){
        int parA=a;
        int parB=b;
        if(rank[parA]==rank[parB]){
            par[parB]=parA;
            rank[parA]++;
        }
        else if(rank[parA]<rank[parB]){
   par[parA]=parB;
        }
        else{
            par[parB]=parA;
        }
    }
    public static void creatGraph(ArrayList<Edge>edge){
        edge.add(new Edge(0, 1, 10));
        edge.add(new Edge(0, 2, 15));
        edge.add(new Edge(0, 3, 30));
        edge.add(new Edge(1, 3, 40));
        edge.add(new Edge(2, 3, 50));
           }
    public static void krushkal(ArrayList<Edge>edge ,int V){
        inti();
       Collections.sort(edge);
       int ans=0 ;
       int count= 0;
       for (int i = 0; count<V-1; i++) {
        Edge e = edge.get(i);
        int parA=find(e.src);
        int parB=find(e.dest);
        if(parA != parB){
            union(e.src, e.dest);
            ans+=e.wt;
            count++;
        }
        
       }
       System.out.println("The minimum cost is : " +ans);
    }
    public static void main(String[] args) {
        ArrayList<Edge>edge = new ArrayList<>();
        creatGraph(edge);
        krushkal(edge, n);
        
    }
    
}
