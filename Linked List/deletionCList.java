public class deletionCList {
    public static void main(String[] args) {
         Node head=new Node(20);
        head.next=new Node(30);
        head.next.next=new Node(40);
    Node lastNode=head.next.next.next=new Node(50);
        
        lastNode.next=head;
        Node temp=head;
    //     lastNode.next=head.next;
    //     temp=null;
    //    head=lastNode.next;
    //    lastNode.next=head;
        
        while(temp.next.next!=head){
            temp=temp.next;
        }

        temp.next=head;

       Node t=head;
       do { 
           System.out.println(t.data);
           t=t.next;
       } while (t!=head);
    
    }    
}
