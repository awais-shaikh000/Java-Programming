// row with maximum sum
public class Multi_directional_array_2 {
    public static void main (String[] args) {
        int[][] arr = {{1,2,3}, {7,8,9}, {4,5,6}};
        int maxSum = Integer.MIN_VALUE;
        int maxRow = 0;
        for (int i=0 ; i < arr.length ; i++){
            int sum=0;  
            for(int j=0 ; j<arr[0].length ; j++){
                sum = sum + arr[i][j];
            }
            if (sum > maxSum){
                maxSum = sum;
                maxRow = i;                
            }
        }
        System.out.println("Maximum Sum is : " + maxSum);
        System.out.println("Row with maximum sum is : " + maxRow);
    }
}
