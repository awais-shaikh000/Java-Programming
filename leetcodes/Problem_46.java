package leetcodes;

import java.util.*;
public class Problem_46 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean[] check = new boolean[arr.length];
        
        Permulations(arr, ans, list, check);
        System.out.println(ans);

    }
    public static List<List<Integer>> Permulations(int[] arr, List<List<Integer>> ans, List<Integer> list, boolean[] check){
        if(list.size() == arr.length){
            List<Integer> temp = new ArrayList<>(list);
            ans.add(temp);
            return ans;
        }
        for(int i=0 ; i<arr.length ; i++){
            if(!check[i]){
                list.add(arr[i]);
                check[i] = true;               
                Permulations(arr, ans, list, check);
                list.remove(list.size()-1);
                check[i] = false;
            }
        }
        return ans;
    }
}
