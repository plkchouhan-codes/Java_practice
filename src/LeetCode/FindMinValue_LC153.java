//20/12/2026
//TC-O(log n)
//SC=O(1)
package LeetCode;

public class FindMinValue_LC153 {
    int value(int []arr) {
        int n = arr.length;
        int last = arr[n - 1];
        int l = 0;
        int h = n - 1;
        int ans = n - 1;
        while (l <= h) {
            int mid = l + (h - l) / 2;
            if (arr[mid] <= last) {
                ans = mid;
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return arr[ans];
    }
    void main(){
        int[]arr = new int[]{3, 4, 5, 1, 2};
        IO.println(value(arr));
    }
}
