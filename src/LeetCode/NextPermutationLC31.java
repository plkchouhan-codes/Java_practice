package LeetCode;

import java.lang.reflect.Array;

public class NextPermutationLC31 {
    void nextper(int[]arr){
        int piv =1;// initially assume no piv is exist
        int n = arr.length;
        // find pivot
        for(int i=n-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                piv =i;
                break;
            }
        }
        // fing right most or greater element > piv nd swap greater element nd piv
        if(piv!=-1){
            for(int i=n-1;i>=0;i--){
                if(arr[i]>arr[piv]){
                    int temp = arr[i];
                    arr[i]=arr[piv];
                    arr[piv]= temp;
                    break;
                }
            }
            // reverse the piv+1 to n-1
            int i=piv+1;
            int j=n-1;
            while(i<j){
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
        }
    }
    void main(){
        int []arr={1,2,3,6,5,4};
        nextper(arr);
       // IO.println(Array.toString(arr));
//        for(int i = 0; i < arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }
        for(int val:arr){
            IO.print(val +" ");
        }
    }
}
