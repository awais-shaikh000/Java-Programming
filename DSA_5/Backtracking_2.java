package DSA_5;

// N-QUEEN PRINTING

public class Backtracking_2 {
    public static void main(String[] args) {
        int n=4;
        char[][] board = new char[n][n];
        for(int i=0; i<n ; i++){
            for(int j=0 ; j<n ; j++){
                board[i][j] = '.';
            }
        }
        NQueens(n, 0, board);
    }

    public static void NQueens(int n, int row, char[][] board){
        if(row == n){
            for(int i=0 ; i<n ; i++){
                System.out.println();
                for(int j=0 ; j<n ; j++){
                    System.out.print(board[i][j] + " ");
                }
            }
            System.err.println();
        }
        if(row<n){
            for(int col = 0 ; col<n ; col++){
                if(isSafe(n, row, col, board)){
                    board[row][col] = 'Q';
                    NQueens(n, row+1, board);
                    board[row][col] = '.';

                }

            }

        }

    }
    public static boolean isSafe(int n, int row, int col, char[][] board){
        
        int i=row-1;
        while(i>=0){
            if(board[i][col] == 'Q') return false;
            i--;
        }

        i=row-1;
        int j=col-1;
        while(i>=0 && j>=0){
            if(board[i][j] == 'Q') return false;
            i--;
            j--;

        }

        i=row-1;
        j=col+1;
        while(i>=0 && j<n){
            if(board[i][j] == 'Q') return false;
            i--;
            j++;
        }

        return true;
    }
}