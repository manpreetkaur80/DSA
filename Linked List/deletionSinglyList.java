

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class deletionSinglyList {
    public static void traverse(Node head){
        Node temp=head;
       while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" -> ");
            temp = temp.next;
        }
        
    }
    public static Node deletionFirst(Node head){
       Node temp=head;
       head=head.next;
       temp=null;

        System.out.println("\n after first deletion\n");
        return head;
    }
    public static void deletionEnd(Node head){
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null; 
         System.out.println("\n after last deletion\n");

    }
    public static void deletePos(Node head){
        Node temp=head;
        Node prev=null;
        int pos=2;
      for(int i=0 ; i<pos-1 & temp!=null;i++){
        prev=temp;
        temp=temp.next;
      }
      prev.next=temp.next;
      temp=null;
      System.out.println("\n after deletion\n");
        
    }
    public static void main(String[] args) {
           Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        traverse(head);
        // head=deletionFirst(head);
        
        // traverse(head);
        // deletionEnd(head);
        // traverse(head);
        deletePos(head);
        traverse(head);
    }
    
}
