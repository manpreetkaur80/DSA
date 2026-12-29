

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class reveseList {
    public static void main(String[] args) {
        Node head=new Node(1);
       head.next=new Node(2);
       head.next.next=new Node(3);
       head.next.next.next=new Node(4);
       head.next.next.next.next=new Node(5);
          Node temp=head;
       while(temp!=null){
        System.out.println(temp.data+"->");
        
            temp=temp.next;
        
    }
       head=reverseFun(head);
    System.out.println("after reverse");
       Node temp1=head;
       while(temp1!=null){
        System.out.println(temp1.data+"->");
    
            temp1=temp1.next;
        
       }
    }
    public static Node reverseFun(Node head){
        Node curr=head;
       Node prev=null;
       Node next;
       while(curr!=null){
            next=curr.next;
            curr.next=prev;
          
            prev=curr;  
              curr=next;
        }
       return prev;
    }
}
