

public class travesalList {
    public static void main(String[] args) {
        Node head=new Node(10);
        int k=2;
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);

        int pos=1;
        Node temp=head;
        while(temp!=null){
            if(pos==k){
                System.out.println(temp.data);
                return;
            }
            temp=temp.next;
            pos++;
        }
    }   
}
