class BubbleSort
{
    static void Sorting(int []arr,int n )
    {
        int temp;
        boolean swap;
        for(int i=0;i<n-1;i++)
        {
            swap=false;
            for(int j=0;j<n-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap=true;
                }

            }
            if(swap=false)
            {
                break;
            }
        }
    }
    static void println(int[] arr,int size)
    {
        
        for(int i=0;i<size;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String args[])
    {
        int arr[]={23,12,34,32,45,22,65};
        int n=arr.length;
        Sorting(arr,n);
        System.out.println("sorted arrsy+");
        println(arr,n);
    }
}