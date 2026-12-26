package LeetCode;

import java.util.HashSet;

import static java.lang.IO.println;

public class StringLC3 {
     int maxlength(String s) {
         HashSet<Character> set = new HashSet<>();
         int start = 0;
         int maxlen = 0;
       //  int end = 0;
         for(int end =0 ;end<s.length(); end++){
             char current = s.charAt(end);
             while(set.contains(current)) {
                 set.remove(s.charAt(start));
                 start++;
             }
             set.add(current);
                 int length = end - start + 1;
                 maxlen = Math.max(maxlen,length);
             }

         return maxlen;
     }
    void main(){
       String s = IO.readln(" Enter the value: ");
       println(s);
      println(maxlength(s));
    }
}
