public class DoublyDelete {
    public static void main(String[] args) {
           Node head=new Node(10);     
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        Node thirdNode=head.next.next.next=new Node(40);
        head.next.next.next.prev=head.next.next;
        // head=deleteFirst(head);
        // head=deleteLast(head);
        
        travesal(head);
    }
    public static Node deleteLast(Node head){
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.prev.next=null;

        return  head;
    }
    public static void travesal(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public static Node deleteFirst(Node head){
        Node temp=head;
        head.next.prev=null;
        head=head.next;
        temp=null;
        return head;

    }
}
class Node {
    int data;
    Node prev;
    Node next;
    
    // Constructor
    Node(int d) {
       data = d;
       prev = next = null;      
    }
};
