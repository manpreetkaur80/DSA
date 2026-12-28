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
       
       int[] arr=new int[10];
       Node temp=head;
        arr[0]=head.data;
            for(int i=1; i<arr.length&&temp.next!=null;i++){
                
                temp=temp.next;
                arr[i]=temp.data;
            }
            System.out.println(Arrays.toString(arr));
       
            for(int i=0 ; i<arr.length;i++){
                for(int j=arr.length-1;j>=0;j--){
                        int val=arr[i];
                        arr[i]=arr[j]-arr[i];
                        arr[j]=val;
                    }
            }
             System.out.println(Arrays.toString(arr));
        }
}
