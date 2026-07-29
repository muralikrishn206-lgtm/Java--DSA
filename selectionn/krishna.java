package selectionn;

import java.util.Arrays;
import java.util.Scanner;

public class krishna {
    public static void selectionSort(int[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int selected = i;
            for (int j = i + 1; j < n; j++) {
                if (ascending ? arr[j] < arr[selected] : arr[j] > arr[selected]) {
                    selected = j;
                }
            }
            if (selected != i) {
                int temp = arr[i];
                arr[i] = arr[selected];
                arr[selected] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            nums[i] = scanner.nextInt();
        }

        System.out.print("Sort ascending or descending? (a/d): ");
        char order = scanner.next().toLowerCase().charAt(0);
        boolean ascending = order != 'd';

        selectionSort(nums, ascending);
        System.out.println("Sorted array: " + Arrays.toString(nums));
        scanner.close();
    }
}

