package DSA_1;

//FIND THE MISSING NUMBER

public class Arrays_16 {

    public static void main(String[] args){
        //Range is 1-7
        int[] arr = {1,2,3,4,5,6};
        int n = arr.length +1 ;
        int expSum = n*(n+1)/2;
        int actSum = 0;

        for (int i=0 ; i<arr.length ; i++){
            actSum = actSum + arr[i];
        }

        if (actSum == expSum){
            System.out.println("No number is missing");
        }else{
            int missingNo = expSum - actSum;
            System.out.println("Missing number is :" +(missingNo));
        }
    }    
}
