//26/11/2026
// Dutch national flag algorithm
// TC - O(n) and SC - O(1)
package LeetCode;

public class SortColorLC75 {
    void SortColor(int []arr){
        int low =0 ;
        int mid = 0;
        int n = arr.length;
         int high = n-1;
         while (mid<=high) {
             if (arr[mid] == 0) {
                 int temp = arr[mid];
                 arr[mid] = arr[low];
                 arr[low] = temp;
                 mid++;
                 low++;
             } else if (arr[mid] == 1) {
                 mid++;
             } else {
                 int temp = arr[mid];
                 arr[mid] = arr[high];
                 arr[high] = temp;
                 high--;

             }
         }

    }
    void main (){
       int []arr = {0,1,0,0,1,2,0,1,2,0};

        SortColor(arr);
        for(int value:arr){
            IO.print(value + " ");
        }


        //IO.println(SortColor(arr));
    }
}
