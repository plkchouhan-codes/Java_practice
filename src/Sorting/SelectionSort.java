package Sorting;

public class SelectionSort {
     void SelctionSort(int[] arr){
         for(int i =0;i<arr.length-1;i++){
             int min =i;
             for (int j =i+1;j<arr.length;j++) {
                 if (arr[j] < arr[min]) {
                    min = j;
                 }
             }
                     int temp = arr[i];
                     arr[i]=arr[min];
                     arr[min]=temp;
         }
     }
     void main(){
         int []arr={5,2,23,4,77};
         SelctionSort(arr);
         for(int value :arr){
             System.out.print(value +" ");
         }
     }
}
