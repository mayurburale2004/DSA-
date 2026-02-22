package Apana_Java.Arrayes;

public class BinarySearch {

public static int  binary_Search(int Numbers[] , int key) {
    int start=0 ;
   int  end = Numbers.length-1;
    while (start<= end) {
        int mid = (start+end)/2;
        if (Numbers[mid]==key) {
            return mid ;
        }
        else if (Numbers[mid]<key) {
            start=mid+1;
            
        }
        else if (Numbers[mid]>key) {
            end =mid-1;
            
        }
       
        
        
    }
    return-1;

    
 }
    public static void main(String[] args) {
        int Numbers []= {10,20,30,40,50,60,70,80,90,100};
        int key=50;
        int index=binary_Search(Numbers, key);
        if (index==-1) {
            System.out.println("The Element not found");


                    }
                    else
                    System.out.println("the element is found in Loaction of "+index);
    }
}
