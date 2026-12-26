package LeetCode;

public class ValidPalindromeLC125 {
    boolean Char(String s){
        int st = 0;
        int end = s.length()-1;
        while(st<=end) {
            if (!Character.isLetterOrDigit(s.charAt(st))) {
                st++;
            } else if (!Character.isLetterOrDigit(s.charAt(end))) {
                end--;
            } else if (Character.toLowerCase(s.charAt(st)) != Character.toLowerCase(s.charAt(end))) {
                return false;
            } else {
                st++;
                end--;
            }
        }
        return true;
        }

    void main(){
        String s = IO.readln("Enter the string: ");
        IO.println(s);
        IO.println(Char(s));
    }
}
