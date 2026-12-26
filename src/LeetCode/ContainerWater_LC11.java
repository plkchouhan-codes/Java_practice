//26-12-26
package LeetCode;

public class ContainerWater_LC11 {
    int mostwater(int[]arr) {
        //-->For Brute force TC-O(n^2)
        int ans = 0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int w=j-i;
                int ht=Math.min(arr[i],arr[j]);
                int currans=w*ht;
                ans =Math.max(currans,ans);
            }
        }
        return ans;
    }
    //-->For optimal approach with TC-O(nlogn), 2pointer approach
    int mostwaterBetter(int[]arr){
        int n=arr.length;
        int lp=0;
        int rp=n-1;
        int ans =0;
        while(lp<rp){//-->we will not use equal bcz lp++ nd rp-- ans=0 ho jyega equal aane pr
            int w=rp-lp;//index ko hi minus krna h
            int ht=Math.min(arr[lp],arr[rp]);
            int currans=w*ht;
            ans=Math.max(ans,currans);
            //--> yah if-else use ho raha kyu ki
            //Move left pointer(lp++) → width decreases
            //Move right pointer(lp--) → width decreases
            if(arr[lp]<arr[rp]){
                lp++;
            }
            else{
                rp--;
            }
//             arr[lp] < arr[rp] ? lp++ : rp--; yah work nhi kr raha 2pointer me
//            IO.print(i);
        }
        return ans;
    }
    void main(){
        int[] arr = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
        IO.println(mostwater(arr));
        IO.println(mostwaterBetter(arr));
    }
}
