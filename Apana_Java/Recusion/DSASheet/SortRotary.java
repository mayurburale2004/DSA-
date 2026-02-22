public class SortRotary {
    public static int Rotary(int arr[],int target){
        int si=0 ,ei=arr.length-1;
       while (si<=ei) {
        int mid=si+(ei-si)/2;
        if (arr[mid]==target) {
            return mid;
        }
        if (arr[si]<=arr[mid]) {
            if (arr[si]<=target&&target<=arr[mid]) {
                ei=mid-1;
                
            }
            
            
        }

       }

    }
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        Rotary(arr, 0);
    }

    
}
