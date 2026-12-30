package DSA_4;

// RECURSION IN ARRAYS

public class Recursion_10 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        

        Print(arr,0);
        System.out.println();
        
        int target = 8;
        System.out.println("Target : " + target);
        boolean ans = Exists(arr, target, 0);
        System.out.println("Target exists : " + ans);
    }

    public static boolean Exists(int arr[], int target, int idx){
        if(idx == arr.length) return false;
        if(arr[idx] == target) return true;
        return Exists(arr, target, idx+1);
    }

    public static void Print(int arr[], int idx){
        if(idx == arr.length) return;
        System.out.print(arr[idx] + " ");
        Print(arr, idx+1);
    }
    
}
