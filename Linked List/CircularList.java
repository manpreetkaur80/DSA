public class CircularList {
    public static void main(String[] args) {
        Node head=new Node(20);
        head.next=new Node(30);
        head.next.next=new Node(40);
    Node lastNode=head.next.next.next=new Node(50);
        Node temp=head;
        lastNode.next=head;
        do {
            System.out.print(temp.data);
            temp = temp.next;
            if (temp != head) System.out.print(" -> ");
        } while (temp != head);
    }
}
