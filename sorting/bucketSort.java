import java.util.*;

public class bucketSort {
    public static void main(String[] args) {
        double arr[]={0.78, 0.17, 0.39, 0.26, 0.72, 0.94, 0.21, 0.12, 0.23, 0.68};
        bucket(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void bucket(double arr[])
    {
        int n=arr.length;
        //initializing emty list , of bbuckets
        List<Double> bucketarr[]=new ArrayList[n];
        
        //creating individual arraylist inside list
          for (int i = 0; i < n; i++) {
            bucketarr[i] = new ArrayList<>();
        }

        //adding element to the buckets 
        for(int i=0 ; i<arr.length;i++)
        {
            int index=(int)( arr[i]*n);
            bucketarr[index].add(arr[i]);
        }
       
        //for each bucket we are calling insertion sort 
        for(int i=0 ; i<bucketarr.length;i++)
        {
           if (bucketarr[i].size() > 1) {
             insertion(bucketarr[i]);
        }
        }


        //merging buckets 
        int index = 0;

for (int i = 0; i < bucketarr.length; i++) {

    for (int j = 0; j < bucketarr[i].size(); j++) {

        arr[index] = bucketarr[i].get(j);

        index++;
    }
}

    }
    public static void insertion(List<Double> bucketarr)
    {
        //individual array list inside , list bucket , 
        for(int i=1 ; i<bucketarr.size();i++)
        {
            double key=bucketarr.get(i);
            int j=i-1;

            while(j>=0 &&bucketarr.get(j)>key )
            {
                bucketarr.set(j+1, bucketarr.get(j));
                j--;
            }

            bucketarr.set(j+1, key);
        }
    }
}
