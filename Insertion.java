public class Insertion
{
    public void sort(int arr[])
    {
        int n=arr.length;
        for(int i=1;i<n;i++)
        {
            int key=arr[i];
            int j=i-1;
            while(j>=0 &&arr[j]>key)
            {
                arr[j+1]=arr[j];
                j=j-1;
            }
            arr[j+1]=key;
        }
    }
        public void printArr(int arr[])
        {
            int n=arr.length;
            for(int i=0;i<n;i++)
            {
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }


    
    public static void main(String args[])
    {
        int arr[]={23,21,33,43,23,1,2,3,5,67,-1,0};
        Insertion in=new Insertion();
        in.sort(arr);
        in.printArr(arr);
    }
}