
public class radixSort {
    public static void main(String[] args) {
        int arr[]={802, 170,45,75,90,24,2,66};
        radix(arr);
    }
   public static int radix(int arr[])
    {   int max=arr[0];

        for(int i=0 ; i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            
            }
        }
            int temp=max;
       for(int exp=1; temp>0;exp*=10)
       {
        countSort(arr,exp);
        temp=temp/10;
        
       }
       return arr[1];
    }
   public static int countSort(int arr[], int exp)
   {
    int count[]=new int[10];
    for(int i=0 ; i<arr.length;i++)
    {
        int dig=(arr[i]/exp)%10;

        for(int j=0 ; j<count.length;j++)
        {
            if(j==dig)
            {
                count[j]++;
            }
        }
    }
    

    return arr[1];
   }
}
