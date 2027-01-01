public class insertionAtPosC {
    public static void main(String[] args) {
        Node head=new Node(20);
        head.next=new Node(30);
        head.next.next=new Node(40);
    Node lastNode=head.next.next.next=new Node(50);
        Node temp=head;
        lastNode.next=head;
        Node newNode=new Node(180);
        int pos=2;
        for(int i=0 ; i<pos-1 && temp.next!=head;i++){
            temp=temp.next;
        }
       
        newNode.next=temp.next.next;
         temp.next=newNode;

         Node t=head;
         do {
            System.out.print(t.data);
            t = t.next;
            if (t != head) System.out.print(" -> ");
        } while (t != head);
    }
}
