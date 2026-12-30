package DSA_1;

// Second largest
public class Arrays_11 {
    
    public static void main(String[] args){
        
        int[] arr = {10, 10, 5, 10, 7};
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;

        for (int i=1 ; i<arr.length ; i++){
            if (largest < arr[i]){
                secondLargest = largest;
                largest = arr[i];
                
            }else if(arr[i]>secondLargest && arr[i] != largest ){
                secondLargest = arr[i];
                }  
            
            if (smallest > arr[i]){
                secondSmallest = smallest;
                smallest = arr[i];
            }else if(secondSmallest> arr[i] && smallest != arr[i]){
                secondSmallest = arr[i];
            }
        }

        System.out.println("Largest = " + largest);
        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second-largest distinct value");
        } else {
            System.out.println("Second Largest = " + secondLargest);
        }

    
        System.out.println("smallest = " + smallest);
        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("No second-smallest distinct value");
        } else {
            System.out.println("Second smallest = " + secondSmallest);
        }
    }
}
