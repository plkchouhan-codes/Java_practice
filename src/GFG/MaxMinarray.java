package GFG;
import java.util.ArrayList;
import java.util.Scanner;
public class MaxMinarray {
        public ArrayList<Integer> getMinMax(int[] arr) {
            // code Here
            Scanner sc=new Scanner(System.in);
            int n=arr.length;
            int max=arr[0];
            int min=arr[0];
            for(int i=0;i<=n-1;i++){
                if(arr[i]>max) {
                    max = arr[i];
                    return null;
                }
                else  { min=arr[i];
                }
            }

            System.out.println(min+" " +max);
            ArrayList<Integer> list = new ArrayList<>();
            list.add(min);
            list.add(max);
            return list;
        }
    }

