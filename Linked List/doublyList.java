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
class doublyList{
    public static void main(String[] args) {
        Node head=new Node(10);     
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        Node thirdNode=head.next.next.next=new Node(40);
        head.next.next.next.prev=head.next.next;

        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println("backward travesal");
        reverse(thirdNode);
    }
    public static void reverse(Node tail){
        while(tail!=null){
            System.out.println(tail.data);
            tail=tail.prev;
        }
    }
}