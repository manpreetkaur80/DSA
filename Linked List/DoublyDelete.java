public class DoublyDelete {
    public static void main(String[] args) {
           Node head=new Node(10);     
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        Node thirdNode=head.next.next.next=new Node(40);
        head.next.next.next.prev=head.next.next;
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
