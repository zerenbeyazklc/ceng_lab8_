import java.util.Scanner;
import java.util.Arrays;
public class ChocolateDistribution {
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }
    public static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[arr.length];
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (arr[i] < arr[j])
                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }
        while (i <= mid)
            temp[k++] = arr[i++];
        while (j <= right)
            temp[k++] = arr[j++];
        for (int x = left; x <= right; x++)
            arr[x] = temp[x];
    }
    public static int[] findMinDifference(int[] arr, int m) {
        if (m <= 0 || m > arr.length)
            return null;
        mergeSort(arr, 0, arr.length - 1);
        int minDifference = Integer.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i <= arr.length - m; i++) {
            int difference = arr[i + m - 1] - arr[i];
            if (difference < minDifference) {
                minDifference = difference;
                bestIndex = i;
            }
        }
        int[] selectedPackets = new int[m];
        for (int i = 0; i < m; i++)
            selectedPackets[i] = arr[bestIndex + i];
        return selectedPackets;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++)
            arr[i] = input.nextInt();
        System.out.print("Enter number of students: ");
        int m = input.nextInt();
        int[] result = findMinDifference(arr, m);
        if (result == null) {
            System.out.println("Invalid number of students!");
        } else {
            int minDifference = result[m - 1] - result[0];
            System.out.println("Selected packets: " + Arrays.toString(result));
            System.out.println("Minimum difference: " + minDifference);
        }
        input.close();
    }
}
