class SelectionSort
{
    void Sorting(int arr[],int n)
    {
        
        for(int i=0;i<n-1;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(arr[j]<arr[min])
                {
                    min=j;

                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }

    }
    void printArr(int arr[],int n)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static void main(String args[])
    {
        SelectionSort obj=new SelectionSort();
        int arr[]={34,22,39,4,3,1,6,9};
        int n=arr.length;
        obj.Sorting(arr,n);
        obj.printArr(arr,n);
    }
}