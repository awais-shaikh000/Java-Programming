package DSA_5;

// UNIQUE PATHS (INCLUDING UP, DOWN, LEFT, RIGHT)

public class Backtracking_1 {
    public static void main(String[] args) {

        int[][] arr = new int[3][3];
        int m = arr.length;
        int n = arr[0].length;
        boolean[][] visited = new boolean [m][n];
        String ans = "";

        System.out.println(UniquePaths(0, 0, m-1, n-1, visited, ans));
    }

    public static int UniquePaths(int rowCurr, int colCurr, int rowLast, int colLast, boolean[][] visited, String ans){

        if(rowCurr>rowLast || colCurr>colLast || rowCurr<0 || colCurr<0 || visited[rowCurr][colCurr]) return 0;

        visited[rowCurr][colCurr] = true;

        if(rowCurr==rowLast && colCurr==colLast){
            System.out.println(ans);
            visited[rowCurr][colCurr] = false;
            return 1;
        }

        int left = UniquePaths(rowCurr, colCurr-1, rowLast, colLast, visited, ans+'L');
        int up = UniquePaths(rowCurr-1, colCurr, rowLast, colLast, visited, ans+'U');
        int right = UniquePaths(rowCurr, colCurr+1, rowLast, colLast, visited, ans+'R');
        int down = UniquePaths(rowCurr+1, colCurr, rowLast, colLast, visited, ans+'D');

        visited[rowCurr][colCurr] = false;
        return left+up+right+down;
    }
}
