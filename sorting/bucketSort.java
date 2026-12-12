import java.util.ArrayList;
import java.util.List;

public class bucketSort {
    public static void main(String[] args) {
        double arr[]={0.78, 0.17, 0.39, 0.26, 0.72, 0.94, 0.21, 0.12, 0.23, 0.68};
        bucket(arr);

    }
    public static void bucket(double arr[])
    {
        int n=arr.length;
        List<Double> bucketarr[]=new ArrayList[n];
        
          for (int i = 0; i < n; i++) {
            bucketarr[i] = new ArrayList<>();
        }

        for(int i=0 ; i<arr.length;i++)
        {
            int index=(int) arr[i]*n;
            bucketarr[index].add(arr[i]);
        }
        System.out.println(bucketarr);
       
    }
}
