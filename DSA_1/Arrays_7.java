package DSA_1;

public class Arrays_7 {
    
    public static void main(String[] args){

        int[] arr = {5,25,20,15,6,7,40,33,30,21,55,56};
        int evencount = 0;
        int oddcount = 0;

        for(int i=0 ; i<(arr.length) ; i++){
            System.out.println(arr[i]);
        }

        for(int i=0 ; i<(arr.length) ; i++){
            if(arr[i] % 2 == 0){
                evencount += 1;
            }else{
                oddcount +=1;
            }
        }
        System.out.println("No. of Even numbers = " + evencount);
        System.out.println("No. of Odd numbers = " + oddcount);

        if(evencount > oddcount){
            System.out.println("No. of even no.s is more");
        }else if(oddcount > evencount){
            System.out.println("No. of odd no.s is more");
        }else{
            
        }
    }
}
