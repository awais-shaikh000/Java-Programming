package DSA_4;

// BINARY SEARCH USING RECURSION

public class Recursion_11 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        int target = 11;

        boolean ans = BinarySearch(arr, target, 0, arr.length-1);
        System.out.println(ans);
    }

    public static boolean BinarySearch(int arr[], int target, int low, int high){
        if(low>high) return false;

        int mid = (low+high)/2;
        if(arr[mid] == target)
            return true;
        else if(arr[mid] < target) 
            return BinarySearch(arr, target, mid+1, high);
        else 
            return BinarySearch(arr, target, low, mid-1);
    }
}
