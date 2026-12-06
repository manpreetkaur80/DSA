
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
        for(int exp=1 ; arr.length/exp<0 ; exp*=10)
        {
            countSort(arr,exp);
        }
        return arr.length;
    }
    public static int countSort(int arr[], int exp)
    {
        return exp;
    }
}
