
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
public class insertionDoubly {
    public static void main(String[] args) {
                Node head=new Node(10);     
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;
        Node newNode=new Node(50);
        head.prev=newNode;
        newNode.next=head;
        newNode.prev=null;
        newNode=head;
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
            
        }
    }
}