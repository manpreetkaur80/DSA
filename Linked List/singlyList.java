
//Node is a class to initialize any node, containing data and next part , then Node is a constructure inside it, called everytime bydefault
//then that adds the data into the variables
class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class singlyList {
    public static void main(String[] args) {
        Node head=new Node(10);     //first node
         head.next=new Node(20);        //second node
         head.next.next=new Node(30);   //third node
         Node temp=head;
        //  do{
        //     System.out.println(temp.data);
        //     temp=temp.next;
        //  }
        //  while(temp.next!=null);
       while (head != null) {
            System.out.print(head.data);
            if (head.next != null)
                System.out.print(" -> ");
            head = head.next;
        }
        
    }
}
