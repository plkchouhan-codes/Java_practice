//25-12-2026
//TC-O(n)
//Better approch and optimal
package LeetCode;

public class MissingNum_LC268 {
    int missingval(int []arr){
        int xor1 =0;
        int xor2=0;
        int n=arr.length;// or arr.length+1
        //1 to N kyu ki yaha i index nhi xor ki vslue repersent kr rshs h
        for(int i=1;i<=n;i++){
            xor1=xor1^i;
        }
        //XOR ke elements ke liye
        for (int i : arr) { // if arr.length+1; u did then here arr.length will execute
            xor2 = xor2 ^ i;
        }
        return xor1^xor2;
    }
    void main(){
        int[] arr = new int[]{3, 0, 1};
        IO.println(missingval(arr));
    }
}
