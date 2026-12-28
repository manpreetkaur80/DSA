import java.util.Arrays;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class modifingList {
    public static void main(String[] args) {
       Node head=new Node(10);
       head.next=new Node(4);
       head.next.next=new Node(5);
       head.next.next.next=new Node(3);
       head.next.next.next.next=new Node(6);
        
       head.next.next.next.next.next=new Node(10);
       int count=0;
       Node curr = head;

        while (curr != null) {
            count++;
            curr = curr.next;
        }

       int[] arr=new int[count];
       Node temp=head;
        arr[0]=head.data;
        //copy elements to the array
            for(int i=1; i<arr.length&&temp.next!=null;i++){
                
                temp=temp.next;
                arr[i]=temp.data;
            }
            System.out.println(Arrays.toString(arr));
       //count the values
          for (int i = 0, j = arr.length - 1; i < j; i++, j--) {

                 int val = arr[i];
                arr[i] = arr[j] - arr[i];
                arr[j] = val;
}
             System.out.println(Arrays.toString(arr));
                
        Node temp2 = head;
        int index = 0;
//copy back too the list
        while (temp2 != null) {
            temp2.data = arr[index];

            temp2 = temp2.next;
            index++;
        }
        Node t = head;

while (t != null) {
    System.out.print(t.data + " -> ");
    t = t.next;
}
System.out.println("null");
    }
}
