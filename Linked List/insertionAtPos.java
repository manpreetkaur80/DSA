class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class insertionAtPos {
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        System.out.println("before insersion\n");
        Node temp=head;
       while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" -> ");
            temp = temp.next;
        }
        
        int pos=2;
        int data=1000;
        Node newNode=new Node(data);
        Node cur=head;
        for(int i=1 ; i<pos-1 && cur!=null;i++){
            cur=cur.next;
        }
        newNode.next=cur.next;
        cur.next=newNode;
        System.out.println("\n after insertion");

        temp=head;
       while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" -> ");
            temp = temp.next;
        }
        
    }
}
