//05/12/2026
//tc = o(9^m) , m = no. of empty cell, sc = o(n)
package LeetCode;

public class SudokuSolverLC37 {
    boolean isvalid(int[][] board,int row,int col,int val){
        for(int i =0;i<9;i++){
            // vertical = col
            if(board[i][col]==val){
                return false;
            }
            // Horizontal = row
            if(board[row][i]==val){
                return false;
            }
            // for grid(3*3)
            if(board[3*(row/3)+(i/3)][3*(col/3)+(i%3)]==val) {
                return false;
            }
        }
        return true;
    }
    boolean Solve(int[][] board){
for(int row =0;row<9;row++) {
    for (int col = 0;col < 9;col++) {
        // Cell is empty
        if (board[row][col] == '.') {
            //recursion start
            for (int val = 0; val <=9; val++) {
                if (isvalid(board, row, col, val)) {
                    board[row][col] = val;
                    // Recursion call itself
                    // if(Solve(board)==true)// recursion call itself (or)
                    if (Solve(board)) {
                        return true;
                    } else {
                        board[row][col] = '.';// Backtracking
                    }
                }
            }
                return false;
            }
        }
    }
    return true;
    }
    void main(){
       int[][] board = new int [][]{{'5', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
          IO.println(Solve(board));
          for(int i=0;i<9;i++){
              for(int j=0;j<9;j++){
                  IO.print(board[i][j]+" ");
              }
              IO.println();
          }
    }
}
