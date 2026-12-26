package Sorting;
import java.util.Scanner;

public class CheckSortedArray {
        static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int arr[];
            System.out.println("Enter the size :");
            int size = sc.nextInt();
            arr = new int[size];
            for (int i = 0; i <= arr.length - 1; i++) {
                System.out.println("Enter the elments :" + i);
                arr[i] = sc.nextInt();
            }
            boolean isorted = true;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] >= arr[i + 1]) {
                    isorted = false;
                    break;
                }
            }
            if (isorted)
                System.out.println("True");
            else System.out.println("False");
        }
    }

