package Apana_Java.Arrayes;

public class LinearSearch {
    public static int linear_Search(String item[] , String key) {
       for (int i = 0; i < item.length; i++) {
        if (item[i]==key) {
            return i;
        }
        
        
       }
       return -1;
        
    }
    public static void main(String[] args) {
        String item[]={"Dosa","Samosa","Idli","Paratha"};
        String key="Paratha";
      int index=  linear_Search(item, key);
      if (index==-1) 
        System.out.println("The iteam not Found");
        else
        System.out.println("The iteam is found in the index: "+index);
      
    }
    
}
