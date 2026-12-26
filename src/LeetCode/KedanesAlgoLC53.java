package LeetCode;

public class KedanesAlgoLC53 {
    int MaxSubarray(int arr[]){
        int MaxSum= Integer.MIN_VALUE;
        int CurrSum =0;
        for(int i =0;i<=arr.length-1;i++){
            CurrSum +=arr[i];
            MaxSum =Math.max(CurrSum,MaxSum);
            if(CurrSum<0){
                CurrSum =0;
            }
        }
        return MaxSum;
    }
    void main(){
        int[] arr={2,4,5,3,5,1};
//      for(int value : arr) {
//          IO.println(value);
//      }
            IO.println(MaxSubarray(arr));
    }
}
