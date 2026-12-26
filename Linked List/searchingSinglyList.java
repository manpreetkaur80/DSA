class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class searchingSinglyList {
    public static void main(String[] args) {
        
    
     Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        Node temp=head;
        int key=50;
        while(temp!=null){
            if(temp.data==key){
                System.out.println("found...!");
                return;
            }
            else{
                System.out.println("not found...!");
            }
            temp=temp.next;
        }
    }
}
