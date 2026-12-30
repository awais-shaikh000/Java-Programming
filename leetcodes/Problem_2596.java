package leetcodes;

// VALID KNOGHTS TOUR

public class Problem_2596 {
    public static void main(String[] args) {
        int[][] arr = {
            {0, 11, 16, 5, 20},
            {17, 4, 19, 10, 15},
            {12, 1, 8, 21, 6},
            {3, 18, 23, 14, 9},
            {24, 13, 2, 7, 22}
        };
        boolean ans = checkValidGrid(arr);
        System.out.println(ans);
    }
    public static boolean checkValidGrid(int[][] arr) {

        return Horse(0, 0, arr, 0);
        
    }

    public static boolean Horse(int row, int col, int[][]arr, int count){
        int n = arr.length;
        if(arr[0][0] != 0){
            return  false;
        }
        if(count == n*n-1){
            return true;
        }
        
        int[] dr = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dl = {-1,  1, -2,  2,-2, 2,-1, 1};

        for(int i=0 ; i<dr.length ; i++){
            int r = row + dr[i];
            int c = col + dl[i];

            if(r<n && r>=0 && c<n && c>=0){
                if(arr[r][c] == count+1){
                    return Horse(r, c, arr, count+1);
                }
            }
        }
        return false;
    }

    
}
