//TRANSPOSE OF A MATRIX

public class Multi_directional_array_6 {
    public static void main(String[] args){
        int[][] arr = {{1,2,3},
                       {4,5,6},
                       {7,8,9}};
        print(arr);
        System.out.println();
        int temp;

        for(int i=0 ; i<arr.length ; i++){
            for(int j=0 ; j<i ; j++){
                if(i!=j){
                    temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
            }
        }
        print(arr);
        
    }
    static void print(int[][] arr){
        for(int i=0 ; i<arr.length ; i++){
            for(int j=0 ; j<arr[0].length ; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
