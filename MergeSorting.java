import java.util.*;

public class MergeSorting {
    public static void DivideArr(int arr[], int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            DivideArr(arr, low, mid);
            DivideArr(arr, mid + 1, high);
            MergeArr(arr, low, mid, high);
        }
    }

    public static void MergeArr(int arr[], int low, int mid, int high) {
        int i = low, j = mid + 1, k = 0;
    
        int b[] = new int[high-low+1]; 

        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                b[k++] = arr[i++];
            } else {
                b[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            b[k++] = arr[i++];
        }
        while (j <= high) {
            b[k++] = arr[j++];
        }

        for (int p = 0; p < b.length; p++) {
            arr[low + p] = b[p];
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

        DivideArr(arr, 0, n - 1);

        System.out.println("After Sorting:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
