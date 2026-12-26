package Sorting;

public class InsertionSort {
    void IS(int [] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
           // int CurrVal=i;
            int CurrVal=arr[i];
            int prevVal = i-1;
        while(prevVal >=0 && arr[prevVal]>CurrVal) {
            //shifting
            arr[prevVal + 1] = arr[prevVal];
            prevVal = prevVal - 1;//space use  p--
        }
        //if(CurrVal>prevVal)
            //Place the CurrentValue
            arr[prevVal+1]=CurrVal;
        }
    }
    void main(){
        int []arr={4,3,6,5,1};
        IS(arr);
        for(int value:arr){
            System.out.print(value +" ");
        }
    }

}
