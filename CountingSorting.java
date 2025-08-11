public class CountingSorting {
    public static int[] countingarr(int arr[])
    {
        int n=arr.length;
        int M=0;
        for(int i=0;i<n;i++)
        {
            M=Math.max(M,arr[i]);
        }
        int[] count=new int[M+1];
        for(int i=0;i<n;i++)
        {
            count[arr[i]]++;
        }
        for(int i=1;i<=M;i++)
        {
            count[i]+=count[i-1];
        }
        int []  output=new int[n];
        for(int i=n-1;i>=0;i--)
        {
            output[--count[arr[i]]]=arr[i];
        }
        return output;






    }
    public static void main(String args[])
    {
        int[] arr={1,0,2,1,0,1,1,5,6,7,5,4,2,2,0,0,1};
        int[] outarr=countingarr(arr);
        for(int i=0;i<outarr.length-1;i++)
        {
            System.out.println(outarr[i]);
        }

    }
    
}
