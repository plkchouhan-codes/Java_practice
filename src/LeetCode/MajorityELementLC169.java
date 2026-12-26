package LeetCode;

public class MajorityELementLC169 {
    int majorityelement(int []arr) {
        int c1 = 0;
        int ans = 0;
        int n = arr.length;
        for (int i = 0; i <= n - 1; i++) {
            if (c1 == 0) {
                ans = arr[i];
                c1++;// yahi majority element hoga
            }
            else if (arr[i] == ans) {
                c1++;// ek inc kr dega
            }
            else {
                c1--;// fir se 0 kr dega
            }
        }
        int c2 = 0;
        for (int i = 0; i <= n - 1; i++) {
            if (arr[i] == ans) {
                c2++;
            }
        }
        if (c2 > (n / 2)) {
            return ans;
        } else {
            return -1;
        }
    }
    void main(){
        int []arr={2,6,2,3,2,2};
        IO.println(majorityelement(arr));
    }
}
