//Reverse all rows and columns in a given matrix

public class Multi_directional_array_4 {
    public static void main(String[] args){
        int[][] arr = {{1,2,3},
                       {4,5,6},
                       {7,8,9}};
        int temp;

        // FOR ROW
        for(int i=0 ; i<arr.length ; i++){
            int start = 0;
            int end = arr[i].length-1;
            while(start<end){
                temp = arr[i][start];
                arr[i][start] = arr[i][end];
                arr[i][end] = temp;
                start++;
                end--;
            }
        }
        for (int i=0 ; i < arr.length ; i++){
            for(int j=0 ; j<arr[0].length ; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        //FOR COLUMN
        // for(int j=0 ; j<arr[0].length ; j++){
        //     int start = 0;
        //     int end = arr[j].length-1;
        //     while(start<end){
        //         temp = arr[start][j];
        //         arr[start][j] = arr[end][j];
        //         arr[end][j] = temp;
        //         start++;
        //         end--;
        //     }
        // }

        // for (int i=0 ; i < arr.length ; i++){
        //     for(int j=0 ; j<arr[0].length ; j++){
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();
        // }
    }
}
