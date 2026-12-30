package DSA_4;

import java.util.*;

// SUM OF SUBSETS

public class Recursion_14 {
    public static void main(String[] args) {
        
        int arr[] = {1,2,1};

        List <Integer> list = new ArrayList<>();

        SumOfSubsets(arr, list, 0, 0);

        Collections.sort(list);
        System.out.println(list);

    }

    public static void SumOfSubsets(int[] arr, List<Integer> list, int idx, int sum){
        if(idx == arr.length){
            list.add(sum);
            return;
        }

        SumOfSubsets(arr, list, idx+1, sum+arr[idx]);
        SumOfSubsets(arr, list, idx+1, sum);
    }
}
