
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
        //insertion at the start
        // newNode.next=head;
        //     head.prev=newNode;
        
        // head=newNode;
        // Node temp=head;
        // while(temp!=null){
        //     System.out.println(temp.data);
        //     temp=temp.next;



        //insertion at the end
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        System.out.println("\n printing temp "+temp.data);
        temp.next=newNode;
        newNode.prev=temp;
        Node t=head;
        while(t!=null){
            System.out.println(t.data);
            t=t.next;
        }
        
    }
}