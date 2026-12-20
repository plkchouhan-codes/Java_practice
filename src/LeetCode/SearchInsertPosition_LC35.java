//20/12/2026
//TC=O(log n)
package LeetCode;

public class SearchInsertPosition_LC35 {
    int insert(int []arr, int target){
        int l=0;
        int h=arr.length-1;
        int ans = arr.length;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(arr[mid]>=target){
                ans=mid;
                h=mid-1;
            }
            else{
                l=mid +1;
            }
        }
        return ans;
    }
    void main(){
        int[] arr = new int[]{1, 3, 5, 6};
        int target = 5;
        IO.println(insert(arr,target));
    }
}
