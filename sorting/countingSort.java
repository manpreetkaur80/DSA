import java.util.*;
public class countingSort {
    public static void main(String[] args) {
        int arr[]={2,5,3,0,2,3,0,3};
        int ans[]=countSort(arr);
        System.out.println("ans : "+Arrays.toString(ans));
    }
    static int[] countSort(int A[])
    {
        int n=A.length;
        if(n==0)
        {
            return new int[0];
        }

        // first of all I am finding max element of the array , A
        int max=A[0];
        for(int i=0; i <n ;i++)
        {
            if(A[i]>max)
            {
                max=A[i];
            }
        }
        //initilizing C arr , a Count arr , filling it with 0
        int C[]=new int[max+1];
        for(int i=0 ; i<C.length;i++)
        {
            C[i]=0;
        }
        // counting the ocuurance of elements
        for(int i=0 ; i<n ;i++)
        {
            C[A[i]]++;
        }
        //prefix sum here
        for(int i=1 ; i<C.length;i++)
        {
            C[i]+=C[i-1];
        }
        // new final arr B 
        int[] B=new int[n];
        for(int i=n-1 ; i>=0 ; i--)
        {
            B[C[A[i]]-1]=A[i];
            C[A[i]]--;
        }    
        return B;
    }

}

