package Sorting;

public class MergeSort {
    void mergesort(int []arr,int s,int e){
        if(s<e){
            int mid = s+(e-s)/2;//break both haves
            mergesort(arr,s,mid);//left haves
            mergesort(arr,mid+1,e);//right haves
            merge(arr,s,mid,e);//merge both haves
        }
    }
    void merge(int []arr,int s,int mid,int e){
        int leftArrlen=mid-s+1;
        int rightArrlen=e-mid;
        int leftarr[] = new int[leftArrlen];
        int rightarr[] = new int[rightArrlen];
        //for left haves
        int k=s;
        for(int i =0; i<leftArrlen;i++){
            leftarr[i] =arr[k];
            k=k+1;
        }
        // for right haves
        k=mid+1;
        for(int j=0;j<rightArrlen;j++){
            rightarr[j]=arr[k];
            k++;
        }
        //Merge exact logic---
        int i=0;
        int j=0;
        k = s;
        while(i<leftArrlen && j<rightArrlen){
            if(leftarr[i]<rightarr[j]){
                arr[k]=leftarr[i];
                i++;
                k++;
            }
            else{
                arr[k]=rightarr[j];
                j++;
                k++;
            }
        }//when both haves is not equal
        //if left consume nd right not then ----
         while(j<rightArrlen){
             arr[k]=rightarr[j];
             j++;
             k++;
         }
         while(i<leftArrlen){
             arr[k]=leftarr[i];
             i++;
             k++;
         }
    }
    void main(){
        int[] arr={2,4,5,3,5,1};
       // int n=arr.length;
       // int s=0;
      //  int e=n-1;
       // int mid =s+(e-s)/2;
       mergesort(arr,0,arr.length-1);
      for(int value :arr) System.out.print(value +" ");
    }
}
