import java.util.*;

public class QuickSort {
    public static int PartitionIn(int arr[], int low, int high) {
        int pivot = arr[high]; 
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) { 
                i++; 
                int temp = arr[i]; 
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
       
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1; 
    }

    public static void QuickSortArr(int arr[], int low, int high) {
        if (low < high) {
            int Partition = PartitionIn(arr, low, high);
            QuickSortArr(arr, low, Partition - 1);
            QuickSortArr(arr, Partition + 1, high); 
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        QuickSortArr(arr, 0, n - 1);

        System.out.println("After sorting:");
        for (int num : arr) {
            System.out.print(num + " "); 
        }
    }
}
