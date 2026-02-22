package Apana_Java.Link_List;

public class LinkList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next =null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if (head==null) {
            head=tail=newNode;
            return;
        }
             newNode.next=head;
             head= newNode;
    }
    public void addLast(int data){
     Node newNode= new Node(data);
     size++;
     if (head==null) {
       head= tail=newNode;
        return;
     }
     tail.next=newNode;
     tail= newNode;
    }
    public void print(){ //O(n)
        Node temp =head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp= temp.next;
            
        }
        System.out.println("NUll");
        
    }
    public void add(int index ,int data){
        Node newNode = new Node(data);
        if (index==0) {
            addFirst(data);
            return;
        }
        size++;
        Node temp = head;
        int i=0;
        while (i<index-1) {
            temp = temp.next;
            i++;
            
        }
        newNode.next=temp.next;
        temp.next= newNode;
    }
    public static int removeFirst(){
        if (size==0) {
           System.out.println("LL is Empty"); 
            return Integer.MIN_VALUE;

        }
        else if(size==1){
               int val=head.data;
               head=tail=null;
               size=0;
               return val;
              
        }
        
        int val = head.data;
        head=head.next;
        size--;
        return val;
    }
    public static int removeLast( ){
        if (size==0) {
            System.out.println("LL is Empty"); 
             return Integer.MIN_VALUE;
 
         }
         else if(size==1){
                int val=head.data;
                head=tail=null;
                size=0;
                return val;
               
         }
         Node prev= head;
         for (int i = 0; i < size-2; i++) {
            prev =prev.next;
            
         }
         int val= prev.next.data;
         prev.next=null;
         tail=prev;
         size--;
            return val;
         
       
    }
    public static int searchKey(int key){
        Node temp=head;
        int i=0;
        while (temp!=null) {
            if (temp.data==key) {
                return i;
                
            }
            temp= temp.next;
            i++;
            
        }
        return -1;
    }
    public void reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;
        while (curr!=null) {
            next=curr.next;
            curr.next=prev;
            prev = curr;
            curr = next;
            
        }
        head=prev;
    }
    public static void main(String[] args) {
        LinkList ll = new LinkList();
        ll.print();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.add(2, 10);
        ll.print();
        System.out.println(ll.size);
        ll.removeFirst();
        ll.print();
        ll.removeLast();
        ll.print();
        System.out.println(searchKey(10));
    }
}
