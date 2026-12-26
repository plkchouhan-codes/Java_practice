//04/12/2026
//In clg
package LeetCode;

import java.util.HashSet;
//optimal
public class ValidSudokoLC36 {
    boolean validsudoko(char[][]board){
        HashSet <String>set=new HashSet<>();
        int n= board.length;
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                char num=board[i][j];
                if(num=='.'){
                    continue;
                }
                String row=num +"in row"+i;
                String col=num+"in col"+j;
                String box=num+"in box"+(i/3)+"_"+(j/3);
                //box id = i*3+j=ans
                if(!set.add(row)||!set.add(col)||!set.add(box)){
                    return false;
                }
            }
        }
        return true;
    }
    void main() {
        char[][] board = new char[][]{{'5', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
    //validsudoko(board);
        IO.println(validsudoko(board));
    }
}
