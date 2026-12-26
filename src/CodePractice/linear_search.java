//26-12-26
//TC-O(n),SC-O(1)
//Linear search- Most optimal approach
package CodePractice;

public class linear_search {
        public int linearSearch(int []arr, int target) {
            //Your code goes here
            int n=arr.length;
            for(int i=0;i<n;i++){
               if(arr[i]==target) {
                   return i;
               }
            }
            return -1;
        }
        void main(){
            int []arr={2, 3, 4, 5, 3};
            int target=6;
            IO.print(linearSearch(arr,target));
        }
    }

