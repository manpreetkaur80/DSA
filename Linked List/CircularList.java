public class CircularList {
    public static void main(String[] args) {
        Node head=new Node(20);
        head.next=new Node(30);
        head.next.next=new Node(40);
    Node lastNode=head.next.next.next=new Node(50);
        Node temp=head;
        lastNode.next=head;

        Node newNode=new Node(12);
        // newNode.next=head;
        // lastNode.next=newNode;
        // head=newNode;

        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.next=head;

        Node t=head;
        do {
            System.out.print(t.data);
            t = t.next;
            if (t != head) System.out.print(" -> ");
        } while (t != head);
    }
}
