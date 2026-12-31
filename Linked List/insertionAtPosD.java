public class insertionAtPosD {
   public static void main(String[] args) {
                 Node head=new Node(10);     
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;
        int pos=3;
        int data=50;
        Node temp=head;
        Node newNode = new Node(18);

            for(int i=1 ; i<pos-1 && temp!=null; i++){
                temp=temp.next;
                   
            }
          newNode.next = temp.next;
            newNode.prev = temp;

            if (temp.next != null) {
                temp.next.prev = newNode;
            }

            temp.next = newNode;
            
            Node n=head;
            while(n!=null){
                System.out.println(n.data);
                n=n.next;
            }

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
