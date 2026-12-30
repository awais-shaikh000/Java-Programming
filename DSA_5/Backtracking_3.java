package DSA_5;

// POSSIBLE N-QUEEN VARIATIONS

public class Backtracking_3 {
    public static void main(String[] args) {
        int n=4;
        char[][] board = new char[n][n];
        for(int i=0; i<n ; i++){
            for(int j=0 ; j<n ; j++){
                board[i][j] = '.';
            }
        }
        int ans = NQueens(n, 0, board);
        System.out.println(ans);
        
    }

    public static int NQueens(int n, int row, char[][] board){
        int count = 0;
        if(row == n){
            return 1;
        }
        if(row<n){
            for(int col = 0 ; col<n ; col++){
                if(isSafe(n, row, col, board)){
                    board[row][col] = 'Q';
                    count += NQueens(n, row+1, board);
                    board[row][col] = '.';

                }

            }

        }
        return count;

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
