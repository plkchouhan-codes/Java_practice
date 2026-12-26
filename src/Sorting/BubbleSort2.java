package Sorting;

public class BubbleSort2 {

     void step1(int [] arr) {
             boolean isSorted = true;
             //If sorted then use
             for (int i = 0; i <= arr.length - 2; i++) {
                 for (int j = 0; j < arr.length - 1; j++) {
                     if (arr[j] > arr[j + 1]) {
                         isSorted = false;
                         break;
                     }
                 }
                 //swap bubble sort
                 for (int j = 0; j < arr.length - i - 2; j++) {
                     if (arr[j] > arr[j + 1]) {
                         int temp = arr[j];
                         arr[j] = arr[j + 1];
                         arr[j + 1] = temp;
                     }
                 }
                 //print
                 for (int value : arr) {
                     System.out.print(value + " ");
                 }
                 System.out.println();
             }
         }

         void step2(int [] arr){
         //Rounding loop or outer loop
         for(int i = 0;i<=arr.length-2;i++){
             // comparision loop  btw arr[j] and arr[j+1]
             for(int j=0;j<=arr.length-2-i;j++){
                 if(arr[j]>arr[j+1]){
                     //Swaping btm arr[j] nd arr[j+1]
                     int temp =arr[j];
                     arr[j] = arr[j+1];
                     arr[j+1] = temp;
                 }
             }
         }
         }
    void main() {
        //int arr[];
        // arr = new int[5];
        int[] arr = {10, 5, 4, 67, 3};
        // step1();
        step2(arr);
        for(int value : arr){
            System.out.print(value + " ");
        }
    }
    }

