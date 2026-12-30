public class Multi_directional_array_8 {
    public static void main(String[] args){
        int[][] arr = {{1,2 ,3 ,4},
                       {5,6 ,7 ,8}, 
                       {9,10,11,12}};
                    
        int rowFirst = 0;
        int rowlast = arr.length-1;
        int colFirst = 0;
        int colLast = arr[0].length-1;

        while(rowFirst<=rowlast && colFirst<=colLast){

            
            for(int j=colFirst ; j<=colLast ; j++){
                System.out.print(arr[rowFirst][j] + " ");
            }
            rowFirst++;
            if(rowFirst>rowlast){
                break;
            }

            for(int i=rowFirst ; i<=rowlast ; i++){
                System.out.print(arr[i][colLast] + " ");
            }
            colLast--;
            if(colLast<colFirst){
                break;
            }

            for(int j=colLast ; j>=colFirst ; j--){
                System.out.print(arr[rowlast][j] + " ");
            }
            rowlast--;
            if(rowlast<rowFirst){
                break;
            }

            for(int i=rowlast ; i>=rowFirst ; i--){
                System.out.print(arr[i][colFirst] + " ");
            }
            colFirst++;
            if(colFirst>colLast){
                break;
            }
            
        }

        
    }
}
