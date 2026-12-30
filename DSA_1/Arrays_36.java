package DSA_1;

public class Arrays_36 {
    public static int[] productExceptSelf(int[] nums) {
        
        int[] product = new int[nums.length];
        

        for (int i=0 ; i<nums.length ; i++){
            int prod =1;
            for(int j=0 ; j<nums.length ; j++){
                if(i!=j){
                    prod = prod * nums[j];
                } 
                product[i] = prod;               
            }          
        }
        return product;
    }

    public static void main(String[] args){
        int[] nums = {1,2,3,4,5};

        int[] result = productExceptSelf(nums);
        for(int i=0 ; i<result.length ; i++){
            System.out.print(result[i] + " ");
        }
        
    }
}
