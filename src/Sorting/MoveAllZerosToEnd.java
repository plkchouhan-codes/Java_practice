package Sorting;

public class MoveAllZerosToEnd {
    void main() {
        int[] nums = {5, 3, 1, 7, 4};
        System.out.println(checkArray(nums));//phle function ko run kro then jo bi value de usse print kro
//        for(int value:nums){
//            System.out.print(value +" ");
//        }
    }

    //int arr[];
    boolean checkArray(int[] nums) {
        int n = nums.length;
        // boolean isSorted = true;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    //isSorted = false;
                    if(Integer.bitCount(nums[j])==Integer.bitCount(nums[j+1])) {
                        int temp = nums[j];
                        nums[j] = nums[j + 1];
                        nums[j + 1] = temp;
                    }
                    else{
                        return false;
                }
            }
        }
//        for (int i = 0; i < n-1; i++) {
//            if (nums[i] > nums[i + 1]){
//            return false;
//        }
    }
    return true;
}
}


