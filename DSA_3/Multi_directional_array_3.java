//Minimum element out of all the maximum elements of each row

public class Multi_directional_array_3 {
    public static void main(String[] args) {
        int[][] arr = {{1,2,10}, {4,11,6}, {7,15,9}};
        int min = Integer.MAX_VALUE;

        for (int i=0 ; i < arr.length ; i++){
                int currMax= Integer.MIN_VALUE;  
                for(int j=0 ; j<arr[0].length ; j++){
                    if(arr[i][j] > currMax ){
                        currMax = arr[i][j];
                    }
                }
                if(currMax < min){
                    min = currMax;
                }
        }
        System.out.println(min);
    }   
}
 
