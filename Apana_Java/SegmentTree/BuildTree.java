package Apana_Java.SegmentTree;

public class BuildTree {
    static int tree[];
    public static void inti(int n){
        tree= new int [4*n];
    }
    public static int build_Tree(int arr[],int i ,int st,int end){
        if(st==end){
            tree[i]=arr[st];
            return arr[st];
        }
        int mid=(st+end)/2;
        build_Tree(arr, 2*i+1, st, mid);
        build_Tree(arr, 2*i+2, mid+1, end);
        tree[i]=tree[2*i+1]+tree[2*i+2];
        return tree[i];
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        int n=arr.length;
        inti(n);
      build_Tree(arr, 0, 0, n-1);
      for (int i : tree) {
        System.out.print(i +" ");
        
      }
    }
    

    
}
