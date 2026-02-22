package Apana_Java.SegmentTree;

public class Max_Segment_Tree {
    static int tree[];
    public static void initi(int n){
        tree=new int [4*n];
    }
    public static void Max_Tree(int i,int si,int sj,int arr[]){
        if(si==sj){
            tree[i]=arr[si];
            return ;
        }
        int mid=(si+sj)/2;
      Max_Tree(2*i+1,si,mid,arr);
      Max_Tree(2*i+2,mid+1,sj,arr);
      tree[i]=Math.max(tree[2*i+1],tree[2*i+2]);

        }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8};
        int n=arr.length;
        initi(n);
        Max_Tree(0, 0, n-1, arr);
      for (int i : tree) {
        System.out.print(i+" ");
        
      }
        
    }
    
}
