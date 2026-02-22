package Apana_Java.Arrayes;

public class Trapping_Rainwater {
    public static int Trapp_Water(int height[]) {
        int n = height.length;
        int leftmax[]=new int[n];
        leftmax[0]=height[0];
        for (int i = 1; i < n; i++) {
            leftmax[i]=Math.max(height[i], leftmax[i-1]);
            
        }
        int Rightmax[]= new int[n];
        Rightmax[n-1]= height[n-1];

        for (int i = n-2; i >=0; i--) {
            Rightmax[i]= Math.max(height[i], Rightmax[i+1]);
            
        }
        int trapped=0;
        for (int i = 0; i < n; i++) {
            int waterlevel =Math.min(leftmax[i], Rightmax[i]);
            trapped+=waterlevel-height[i];
            
        }
        return trapped;
        
    }
    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};
       System.out.println( Trapp_Water(height));
        
    }
}
