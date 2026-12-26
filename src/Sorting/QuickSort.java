package Sorting;

public class QuickSort {
    void quicksort(int []arr,int st,int end) {
        if (st <= end) {
            //partitioning
            int p = partition(arr,st,end);//p =pivotIndex
            quicksort(arr, st, p - 1);//left
            quicksort(arr, p + 1, end);//right
        }

    }
        int partition(int []arr,int st,int end){
        int pivot=arr[end];
        int i =st-1;
        for(int j=st;j<=end-1;j++) {
            if (arr[j] <= pivot) {
                i = i + 1;
                swap(arr, i, j);
            }
        }
            int temp = arr[i+1];
            arr[i+1] = arr[end];
            arr[end] = temp;
            return i+1;
        }
        void swap(int []arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j]=temp;
        }
    void main(){
        int []arr={3,4,2,5,1};
 //      int n=arr.length;
//     int st=arr[0];
//        int end =arr[n];
          quicksort(arr,0,arr.length-1);
        for(int value :arr){
            System.out.print(value +" ");
        }
    }
}
