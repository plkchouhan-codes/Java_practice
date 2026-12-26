//09/10/26
//Desecending order of bubble sort
package Sorting;

public class BubbleSortDecending {
    static void main(String[] args) {
        //int arr[];
        // arr = new int[5];
        int[] arr = {10, 5, 4, 67, 3};

        boolean isSorted = true;
        //If sorted then use
        for (int i = 0; i <= arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    isSorted = false;
                    break;
                }
            }
            //swap bubble sort
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            //print
            for (int value:arr) {
                System.out.print(value + " ");
            }
          System.out.println();

        }
    }
}
