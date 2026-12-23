//23/12/26
package LeetCode;

public class FindDuplicateEle_LC287 {
    void main(){
        int[] nums = new int[]{1, 3, 4, 2, 2};
        IO.println(findDuplicate(nums));
    }
        public int findDuplicate(int[] nums) {
            int l=1;
            int h=nums.length-1;
            while(l<h){
                int count=0;
                int mid=l+(h-l)/2;
                for(int i=0;i<nums.length;i++){
                    if(nums[i]<=mid){
                        count++;
                    }
                }
                if(count>mid){
                    h=mid;
                }
                else{
                    l=mid+1;
                }
            }
            return l;
        }
    }

