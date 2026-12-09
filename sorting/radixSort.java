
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
    
    int output[] = new int[arr.length];
    int count[]=new int[10];
    for(int i=0 ; i<arr.length;i++)
    {
        int dig=(arr[i]/exp)%10;
        count[dig]++;
    }
    for(int i=1 ; i<count.length;i++)
    {
        count[i]+=count[i-1];
        
    }
    for(int i=0 ; i<count.length;i++)
    {

    }
    int output[] = new int[arr.length];
    return arr[1];
   }
}
