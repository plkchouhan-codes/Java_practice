//20/12/26
//O(log(m*n)
//O(1)
package LeetCode;

public class Search2DArray_LC74 {
    boolean search(int [][]arr,int target){
        int n = arr.length;//row
        int m = arr[0].length;//col
        int l = 0;
        int h =(n*m)-1;//for last idx
        while(l<=h){
            int mid = l+(h-l)/2;
            int val = arr[mid/m][mid%m];// always div nd mod with no. od columns
            if(val==target){
                return true;
            }
           else if(val<target){
                l=mid+1;
            }
           else{
               h=mid-1;
            }
        }
        return false;
    }
    void main(){
        int[][] arr = new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int target = 3;
        IO.println(search(arr,target));
    }
}
