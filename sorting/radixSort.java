
public class radixSort {
    public static void main(String[] args) {
        int arr[]={802, 170,45,75,90,24,2,66};
        radix(arr);
        for(int i = 0; i < arr.length; i++)
        {
             System.out.print(arr[i] + " ");
        }
    }
   public static void radix(int arr[])
    {

        //firstly we want to recognise maximum element of the array , 
           int max=arr[0];

        for(int i=0 ; i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }

        //we will iterate the loop for 3 times as it is 802 is max element containing 3 digits , exp=ddigit position , 
        int temp=max;
        for(int exp=1; temp>0;exp*=10)
        {
            countSort(arr,exp);
            temp=temp/10;
        }
  
    }
   public static void countSort(int arr[], int exp)
   {
    
    // count array for counting sort , output temp arr 
        int count[]=new int[10];
        int output[] = new int[arr.length];

    // dig stores the curent digit , for 802 , first is 2 , then next call 0 next call 8 , we are counting occurance of the dig in count sort 
        for(int i=0 ; i<arr.length;i++)
        {
            int dig=(arr[i]/exp)%10;
            count[dig]++;          
        }

    //doing prefix sun of count sort 
        for(int i=1 ; i<count.length;i++)
        {
            count[i]+=count[i-1];
   
        }
    
    // putting dig in the output bucket , as we travese revese in count sort, doing same 
        for(int i=arr.length-1 ; i>=0;i--)
        {
            int dig=(arr[i]/exp)%10;
            int pos=count[dig]-1;
            output[pos]=arr[i];
            count[dig]--;
        }
    
        for(int i = 0; i < arr.length; i++)
        {
            arr[i]=output[i];
        }
   
   }
}

//(802 / 1) % 10	2 , where 1 , 10 100 is value of exp 
//(802 / 10) % 10	0
//(802 / 100) % 10	8