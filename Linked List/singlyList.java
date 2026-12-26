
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
public class singlyList{
    public static void beginning(Node head){
        System.out.println("\n After inserttion in beginning ");
        Node newNode=new Node(50);
        newNode.next=head;
        head=newNode;
    }
    public static void end(Node head) {
        Node temp1=head;
                Node temp=head;
                Node newNodeEnd=new Node(100);
         while (temp != null) {
        temp=temp.next;
        }
        temp.next=newNodeEnd;
        System.out.println("\nInsertion at the end");
         
         while (temp1 != null) {
            System.out.print(temp1.data);
            if (temp1.next != null)
                System.out.print(" -> ");
            temp1 = temp1.next;
        }
    }
    public static void traverse(Node head){
    Node      temp=head;
       while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" -> ");
            temp = temp.next;
        }
        
    }
    public static void main(String[] args) {
        Node head=new Node(10);     //first node
         head.next=new Node(20);        //second node
         head.next.next=new Node(30);   //third node
         Node temp=head;
        traverse(head);
         beginning(head);
         traverse(head);
        end(head);
        traverse(head);
    }
}
