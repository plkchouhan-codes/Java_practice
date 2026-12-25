//25-12-26
package LeetCode;

public class MaxConsecutive_LC485 {
    int consecutive(int[]arr){
       // int n=arr.length;
        int maxi=0;
        int cnt=0;
        for (int j : arr) {
            if (j == 1) {
                cnt++;
                maxi = Math.max(maxi, cnt);
            } else {
                cnt = 0;
            }
        }
        return maxi;
    }
    void main(){
        int[] arr = new int[]{1, 1, 0, 1, 1, 1};
        IO.println(consecutive(arr));
    }
}
