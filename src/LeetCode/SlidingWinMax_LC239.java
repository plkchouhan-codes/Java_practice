//27-12-26
//TC,SC--O(n)
package LeetCode;
import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWinMax_LC239 {
   int[] slidingmax(int []arr, int k){
        int n=arr.length;
        int [] ans=new int[n-k+1];
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            //Remove one of window index
            if(!dq.isEmpty() && dq.peekFirst()<=i-k){
                dq.pollFirst();
            }
            //remove smaller elements
            while(!dq.isEmpty() && arr[dq.peekLast()]<=arr[i]){
                dq.pollLast();
            }
            //add current index
            dq.offerLast(i); // last me add krta deque ke isliye
            //store max
            if(i>=k-1 && !dq.isEmpty()){
                ans[i-k+1] =arr[dq.peekFirst()];
            }
        }
        return ans;
    }
    void main(){
        int[] arr = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int []result =(slidingmax(arr,k));
        for(int i:result){
            IO.print(i +" ");
        }
    }
}
