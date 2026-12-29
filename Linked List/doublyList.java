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
        
    }
}