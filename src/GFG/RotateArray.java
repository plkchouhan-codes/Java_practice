package GFG;

import java.util.Arrays;

// Left rotate an array by d places
// TC: O(n), SC: O(1)
public class RotateArray {
    public void rotateArr(int[] arr, int d) {
        int n = arr.length;
        if (n == 0) return;
        d = d % n;
        reverse(arr, 0, d - 1);
        reverse(arr, d, n - 1);
        reverse(arr, 0, n - 1);
    }

    private void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int temp = arr[l];
            arr[l++] = arr[r];
            arr[r--] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        new RotateArray().rotateArr(arr, 2);
        System.out.println(Arrays.toString(arr)); // [3, 4, 5, 1, 2]
    }
}
