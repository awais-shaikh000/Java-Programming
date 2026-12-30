public class Multi_directional_array_7 {
    public static void main(String[] args){
        int[][] arr = {{1 ,4 ,7 ,11,15}, 
                       {2 ,5 ,8 ,8 ,19}, 
                       {3 ,6 ,9 ,16,22},
                       {10,13,14,17,24}, 
                       {18,21,23,26,30}};
        int target = 16;
        boolean found = false;
        for(int i=0 ; i<arr.length ; i++){
            int low = 0;
            int high = arr[0].length-1;
            while(!found && low<=high){ 
                
                int mid = (low+high)/2;
                if(arr[i][mid] == target){
                    found = true;
                    break;
                }else if(arr[i][mid]<target){
                    low = mid+1;
                }else{
                    high = mid-1;
                }
            }
        }
        if(found){
            System.out.println("Element found");
        }else{
            System.out.println("not found");
        }

    }
}
