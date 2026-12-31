public class deleteDInd {
    public static void main(String[] args) {
         Node head=new Node(10);     
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        Node thirdNode=head.next.next.next=new Node(40);
        head.next.next.next.prev=head.next.next;
        Node temp=head;
        int pos=2;
        for(int i=0 ; i<pos-1 && temp!=null;i++){
                temp=temp.next;
        }
            if (temp != null) {

            if (temp.prev != null) {
                temp.prev.next = temp.next;
            }

            if (temp.next != null) {
                temp.next.prev = temp.prev;
            }
        }
        Node t=head;
        while (t!=null) {
            System.out.println(t.data);
            t=t.next;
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
