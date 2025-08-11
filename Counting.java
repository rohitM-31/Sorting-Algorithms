
public class Counting
{
    public static int[] CountingSort(int arr[]){
    
      int N=arr.length;
      int M=0;
      for(int i=0;i<N;i++)
      {
        M=Math.max(M,arr[i]);
      }
      int[] count=new int[M+1];
      for(int i=0;i<N;i++)
      {
        count[arr[i]]++;
      }
      for(int i=1;i<=M;i++)
      {
        count[i]+=count[i-1];
      }
      int[] arr1=new int[N];
      for(int i=N-1;i>0;i--)
      {
        arr1[count[arr[i]]-1]=arr[i];
        count[arr[i]]--;
      }
      return arr1;

    }
    public static void main(String arrgs[])
    {
        int arr[]={3,4,5,0,4,3,5,4,5,4,3,0,4,9};
        int arr1[]=CountingSort(arr);
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr1[i]);
        }



    }

}