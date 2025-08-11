import java.util.Scanner;

public class MergeSort {
    public static void Dividearr(int[] arr, int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            Dividearr(arr, low, mid);
            Dividearr(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }
    }

    public static void merge(int arr[], int low, int mid, int high) {
        int i = low;
        int j = mid + 1;
        int k = low;
        int n = arr.length;
        int[] b = new int[n];
        
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                b[k] = arr[i];
                i++;
            } else {
                b[k] = arr[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            b[k] = arr[i];
            i++;
            k++;
        }
        while (j <= high) {
            b[k] = arr[j];
            j++;
            k++;
        }
        
        for (k = low; k <= high; k++) {
            arr[k] = b[k];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Dividearr(arr, 0, n - 1);

        System.out.println("Sorted array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
