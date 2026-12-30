package DSA_4;

//Unique paths

public class Recursion_9 {
    public static void main(String[] args){
        int[][] arr = new int [2][2];

        int ans = uniquePaths(arr.length, arr[0].length);
        System.out.println(ans);
    }

    public static int uniquePaths(int m, int n){

        if(m==1) return 1;
        if(n==1) return 1;

        return uniquePaths(m-1, n) + uniquePaths(m, n-1);
    }


}
