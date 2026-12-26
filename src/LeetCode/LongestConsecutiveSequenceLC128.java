package LeetCode;

import java.util.HashSet;

public class LongestConsecutiveSequenceLC128 {
    int lcs(int []arr){
        //not repeat insert element into hashset
        HashSet<Integer> set=new HashSet<>();
        for(int num:arr){
            set.add(num);
        }
        // find start point
        int maxlen=0;
        for(int num:arr) {
            if (!set.contains(num - 1)){
                int count = 1;
                int cur=num;
                //count consecutive numbers
                while(set.contains(cur+1)){
                    cur++;
                    count++;
                }
                maxlen=Math.max(maxlen,count);
            }
        }
        return maxlen;
    }
    void main(){
        int []arr={100,4,200,1,0,3,2};
        IO.println(lcs(arr));
    }
}
