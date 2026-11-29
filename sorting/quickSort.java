import java.util.*;
class quickSort{
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        quickSorting(arr, 0, arr.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr));

    }
    static void quickSorting(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSorting(arr, low, pi - 1);
            quickSorting(arr, pi + 1, high);
        }
    }
    static int partition(int[] arr, int low, int high){
        int pivot=arr[low];
        int i=low+1;
        int j=high;
        while(i<j){
            while(arr[i]<=pivot&&i<high)
            {
                i++;
            }
            while(arr[j]>pivot)
            {
                j--;
            }
            if(i<j)
            {
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp=arr[low];
        arr[low]=arr[j];
        arr[j]=temp;
        return j;

    }
}