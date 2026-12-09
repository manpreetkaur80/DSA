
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
        temp=temp/10;
       }
       return arr[1];
    }
   
}
