package GFG;

//import static sun.swing.MenuItemLayoutHelper.max;

public class MaxProfit {
        public int maxProfit(int[] prices) {
            int maximum = 0;
            for(int i=0;i<=prices.length-1;i++){
                int Buy =prices[i];
                for(int j=i+1;j<=prices.length-1;j++){
                    int sell= prices[j];
                    int profit = (sell- Buy);
                    maximum = Math.max(maximum,profit);
                }
            }
//            if(maximum <0) {
//                return 0;
//            }
            return maximum;
        }
        void main(){
            int []prices={7,1,5,3,6,4};
           // for(int i=0;i<=prices.length-1;i++){}
//            for(int value:prices){
//                System.out.println(value);
//            }
           System.out.println(maxProfit(prices));



        }
    }

