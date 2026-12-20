//19/12/2026
package LeetCode;

public class Peak_idx_LC852 {
    int peak(int[]arr){
        int l=0;
        int h=arr.length-1;
        while(l<h){
            int mid=l+(h-l)/2;
            if(arr[mid]<arr[mid+1]){
                l=mid+1;
            }
            else{
                h=mid;
            }
        }
        return l;
    }
    void main(){
       int [] arr = {0,1,0};
      IO.println(peak(arr));
    }
}
