package LeetCode;

public class PowXN_LC50 {
   double power(double x , int n){
        long binform = n;
        double ans = 1.0;
        while(binform>0){
            if(binform%2==1) {
                ans *= x;
            }
                x*=x;//x^2
                binform/=2;
        }
        return ans;
    }
    void main(){
       double x =  2.00000;
        int n = 10;
        IO.println(power(x,n));
    }
}
