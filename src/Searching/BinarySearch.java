package Searching;

// Binary search on a sorted array
// TC: O(log n), SC: O(1)
public class BinarySearch {
    static int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38};
        System.out.println(search(arr, 23)); // 5
        System.out.println(search(arr, 7));  // -1
    }
}
