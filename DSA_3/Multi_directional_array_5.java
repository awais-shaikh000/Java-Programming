// Snake printing
public class Multi_directional_array_5 {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3,4},
                       {5,6,7,8}, 
                       {9,10,11,12}};

        // FOR ROW WISE SNAKE PRINTING
        // for(int i=0 ; i<arr.length ; i++){
        //     if(i%2==0){
        //         for(int j=0 ; j<arr[0].length ; j++){
        //             System.out.print(arr[i][j] + " ");
        //         }
        //     }else{
        //         for(int j=arr[0].length-1 ; j>=0 ; j--){
        //             System.out.print(arr[i][j] + " ");
        //         }
        //     }
        //     System.out.println();
        // }

        //FOR COLUMN WISE SNAKE PRINTING
        
        for(int j=0 ; j<arr[0].length ; j++){
            if(j%2==0){
                for(int i=0 ; i<arr.length ; i++){
                    System.out.print(arr[i][j] + " ");
                }
            }else{
                for(int i=arr.length-1 ; i>=0 ; i--){
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }

    }
}
